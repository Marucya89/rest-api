package ru.netology.rest;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

public class MobileBankApiTest {

    @Test
    public void ShouldMakeRequest(){
        given()
                .baseUri("http://localhost:9999/api/v1")
                .when()
                .log()
                .all()
                .get("/demo/accounts")
                .then()
                .log()
                .all()
                .statusCode(200)
                .header("Content-Length", "433")
                .contentType(ContentType.JSON).body("", hasSize(3))
                .body("[0].currency", equalTo("RUB"))
                .body("[0].balance", equalTo(992821429));
    }
}
