package net.benfro.balthasar.bootstrap;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

/**
 * End to end through all layers against PostgreSQL (Dev Services). Keep these few.
 */
@QuarkusTest
class FormApiTest {

    @Test
    void creates_a_form_and_adds_a_question() {
        String formLocation = given()
                .contentType(ContentType.JSON)
                .body("""
                        {"title":"Favorite pajs","description":"Survey about pajs"}
                        """)
                .when().log().all().post("/forms")
                .then().log().all().statusCode(201)
                .extract().header("Location");

        given().contentType(ContentType.JSON)
                .body("""
                        {"text":"Which pajs are your favorite? Select max three","category":"MULTI_OPTION","optionLabels":["Apple","Cherry","Pumpkin"]}
                        """)
                .when().log().all().post(formLocation + "/questions")
                .then().log().all().statusCode(201);

        given().when().log().all().get(formLocation)
                .then().log().all().statusCode(200)
                .body("title", equalTo("Favorite pajs"))
                .body("questions", hasSize(1))
                .body("questions[0].category", equalTo("MULTI_OPTION"))
                .body("questions[0].options", hasSize(3));
    }
}
