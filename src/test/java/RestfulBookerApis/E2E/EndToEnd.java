package RestfulBookerApis.E2E;

import Data.DataForTests;
import Pojo.Bookingdates;
import Pojo.PojoPatch;
import Pojo.PojoPut;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.hamcrest.CoreMatchers;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class EndToEnd extends Data.DataForTests {
    @Test(dataProvider = "DataForPost")
    public void PostCreateToken(String username, String pass) {
        RestAssured.baseURI = BaseUri;
        JSONObject request = new JSONObject();
        request.put("username", username);
        request.put("password", pass);
        Response response =
                given()
                        .header("Content-Type", "application/json")
                        .body(request.toJSONString()).log().all()
                        .post("/auth")
                        .then()
                        .assertThat().statusCode(200)
                        .assertThat().body("token", CoreMatchers.notNullValue())
                        .extract().response();
        DataForTests.token = response.jsonPath().getString("token");

    }

    @Test(dependsOnMethods = "PostCreateToken")
    public void CreatNewBooking() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        Bookingdates bookingdates = new Bookingdates("2018-01-01", "2019-01-01");
        PojoPut pojo = new PojoPut("jim", "brown", 111, true, bookingdates,
                "Breakfast");
        Response response =
                given()
                        .header("Content-Type", "application/json")
                        .body(pojo).log().all()
                        .when()
                        .post("/booking")
                        .then()
                        .assertThat().statusCode(200)
                        .assertThat().body("booking.firstname", CoreMatchers.equalTo(pojo.getFirstname()))
                        .assertThat().body("booking.lastname", CoreMatchers.equalTo(pojo.getLastname()))
                        .assertThat().body("booking.totalprice", CoreMatchers.equalTo(pojo.getTotalprice()))
                        .assertThat().body("booking.depositpaid", CoreMatchers.equalTo(pojo.isDepositpaid()))
                        .assertThat().body("booking.bookingdates.checkin", CoreMatchers.equalTo(bookingdates.getCheckin()))
                        .assertThat().body("booking.bookingdates.checkout", CoreMatchers.equalTo(bookingdates.getCheckout()))
                        .assertThat().body("booking.additionalneeds", CoreMatchers.equalTo(pojo.getAdditionalneeds()))
                        .log().all()
                        .extract().response();
        DataForTests.NewBookingId = response.jsonPath().getInt("bookingid");

    }

    @Test(dependsOnMethods = "CreatNewBooking")
    public void PatchUpdateBookingById() {
        RestAssured.baseURI = BaseUri;
        PojoPatch pojo = new PojoPatch("James", "Brown", 222);
        given()
                .header("Content-Type", "application/json")
                .header("Cookie", "token=" + DataForTests.token)
                .body(pojo).log().all()
                .when()
                .patch("/booking/" + DataForTests.NewBookingId)
                .then()
                .assertThat().statusCode(200)
                .assertThat().body("firstname", CoreMatchers.equalTo(pojo.getFirstname()))
                .assertThat().body("lastname", CoreMatchers.equalTo(pojo.getLastname()))
                .assertThat().body("totalprice", CoreMatchers.equalTo(pojo.getTotalprice()))
                .log().all();
    }


    @Test(dependsOnMethods = "PatchUpdateBookingById")
    public void DeleteBookingById() {
        RestAssured.baseURI = BaseUri;
        given()
                .header("Content-Type", "application/json")
                .header("Cookie", "token=" + DataForTests.token)
                .when()
                .delete("/booking/" + DataForTests.NewBookingId)
                .then()
                .assertThat().statusCode(201)
                .log().all();
    }

    }
