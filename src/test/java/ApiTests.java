import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

public class ApiTests {

    @Test
    public void getRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .when().get("/get?foo1=bar1&foo2=bar2")
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .and().body("args.foo1", is("bar1"))
                .and().body("args.foo2", is("bar2"));

    }

    @Test
    public void postRawText() {
        given()
                .baseUri("https://postman-echo.com")
                .body("This is expected to be sent back as part of response body.")
                .when().post("/post")
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .and().body("data", is("This is expected to be sent back as part of response body."));
    }

    @Test
    public void postFormData() {
        given()
                .baseUri("https://postman-echo.com")
                .formParam("foo1", "bar1")
                .formParam("foo2", "bar2")
                .header("Content-Type", "application/x-www-form-urlencoded; charset=utf-8")
                .when().post("/post")
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .and().body("form.foo1", is("bar1"))
                .and().body("form.foo2", is("bar2"));
    }

    @Test
    public void putRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .body("This is expected to be sent back as part of response body.")
                .when().put("/put")
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .and().body("data", is("This is expected to be sent back as part of response body."));
    }

    @Test
    public void patchRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .body("This is expected to be sent back as part of response body.")
                .when().patch("/patch")
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .and().body("data", is("This is expected to be sent back as part of response body."));
    }

    @Test
    public void deleteRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .body("This is expected to be sent back as part of response body.")
                .when().delete("/delete")
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .and().body("data", is("This is expected to be sent back as part of response body."));
    }
}
