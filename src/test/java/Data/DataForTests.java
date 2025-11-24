

package Data;

import org.testng.annotations.DataProvider;

public class DataForTests {
    public static final String BaseUri="https://restful-booker.herokuapp.com";
    public static String token;
    public static final String baseUri = "https://restful-booker.herokuapp.com";
    public static int bookingId = 3;
    public static int updateId = 4;
    public static int deleteId = 5;
    public static int NewBookingId;

    @DataProvider(name = "DataForPost")
    public static Object[][] dataForPost()
    {
        return new Object[][]{{"admin", "password123"}};
    }

    @DataProvider(
            name = "DataForBookingByDate"
    )
    public static Object[][] dataForBookingByDate() {
        return new Object[][]{{"2014-03-13", "2014-05-2"}};
    }

    @DataProvider(
            name = "DataForBookingByName"
    )
    public static Object[][] dataForBookingByName() {
        return new Object[][]{{"Sally", "Brown"}};
    }

    @DataProvider(
            name = "DataForPut"
    )
    public static Object[][] dataForPut() {
        return new Object[][]{{"2023-10-01", "2023-10-10"}};
    }

    @DataProvider(
            name = "DataForNegativePost"
    )
    public static Object[][] dataForNegativePost() {
        return new Object[][]{{"ahmed", "password123"}};
    }
}
