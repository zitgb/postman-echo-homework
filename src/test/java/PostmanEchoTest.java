import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostmanEchoTest {

    @Test
    void shouldReturnData() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("text/plain; charset=UTF-8")
                .body("some dataa")
                .when()
                .post("/post")
                .then()
                .log().body()
                .statusCode(200)
                .body("data", equalTo("some data"));
    }
}
