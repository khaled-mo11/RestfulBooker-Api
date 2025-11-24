
package RestfulBookerApis.InValidTcs;

import Data.DataForTests;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.json.simple.JSONObject;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Pojo.Bookingdates;
import Pojo.PojoPatch;
import Pojo.PojoPut;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.junit.internal.matchers.StringContains.containsString;

public class NegativeTCs extends DataForTests {
    @BeforeClass
    public void PostCreateToken() {
        RestAssured.baseURI = BaseUri;
        JSONObject request = new JSONObject();
        request.put("username", "admin");
        request.put("password", "password123");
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

    @Test(dataProvider = "DataForNegativePost")
    public void NegativePostCreateToken(String username, String pass) {
        RestAssured.baseURI = baseUri;
        JSONObject request = new JSONObject();
        request.put("username", username);
        request.put("password", pass);
        given()
                .header("Content-Type", "application/json")
                .body(request.toJSONString()).log().all()
                .post("/auth")
                .then()
                .assertThat().statusCode(200)
                .assertThat().body("reason", equalTo("Bad credentials"));

    }

    @Test
    public void GetBookingInvalidId() {
        RestAssured.baseURI = BaseUri;
        given()
                .header("Content-Type", "application/json")
                .when()
                .get("/booking/abcd")
                .then()
                .assertThat().statusCode(404)
                .assertThat().body(equalTo("Not Found"));
    }


    @Test
    public void PutUpdateBookingByInvalidId() {
        RestAssured.baseURI = BaseUri;
        Bookingdates bookingdates = new Bookingdates("2018-01-01", "2019-01-01");
        PojoPut pojo = new PojoPut("james", "brown", 111, true, bookingdates,
                "Breakfast");
        given()
                .header("Content-Type", "application/json")
                .header("Cookie", "token=" + DataForTests.token)
                .body(pojo).log().all()
                .put("/booking/5546")
                .then()
                .assertThat().statusCode(405)
                .assertThat().body(equalTo("Method Not Allowed"));
    }

    @Test
    public void PatchUpdateBookingByInValidId() {
        RestAssured.baseURI = BaseUri;
        PojoPatch pojo = new PojoPatch("Michael", "Jackson" , 222);
        given()
                .header("Content-Type", "application/json")
                .header("Cookie", "token=" + DataForTests.token)
                .body(pojo).log().all()
                .patch("/booking/6565")
                .then()
                .assertThat().statusCode(405)
                .assertThat().body(equalTo("Method Not Allowed"));


    }

    @Test
    public void DeleteBookingAlreadyDeletedId() {
        RestAssured.baseURI = BaseUri;
        given()
                .header("Content-Type", "application/json")
                .header("Cookie", "token=" + DataForTests.token)
                .delete("/booking/" + deleteId)
                .then()
                .assertThat().statusCode(405)
                .assertThat().body(equalTo("Method Not Allowed"));

    }

    @Test
    public void GetDeletedBooking() {
        RestAssured.baseURI = BaseUri;
        given()
                .header("Content-Type", "application/json")
                .when()
                .get("/booking/" + deleteId)
                .then()
                .assertThat().statusCode(404)
                .assertThat().body(equalTo("Not Found"));
    }
}
