package com.academy.identity;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;

@QuarkusTest
class AuthResourceTest {
  @Test void register_and_login(){
    var email = "test+"+System.currentTimeMillis()+"@acme.com";
    given().contentType("application/json").body(String.format("{\"email\":\"%s\",\"password\":\"secret\",\"name\":\"Test\",\"role\":\"STUDENT\"}", email))
      .when().post("/auth/register").then().statusCode(201);

    var token = given().contentType("application/json").body(String.format("{\"email\":\"%s\",\"password\":\"secret\"}", email))
      .when().post("/auth/login").then().statusCode(200)
      .extract().path("token");

    given().header("Authorization","Bearer "+token)
      .when().get("/users/me").then().statusCode(200);
  }
}
