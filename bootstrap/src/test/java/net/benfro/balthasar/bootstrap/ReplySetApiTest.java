package net.benfro.balthasar.bootstrap;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

/**
 * End to end through all layers against PostgreSQL (Dev Services). Keep these few.
 * Needs an existing question, so it first creates a form and a question for it through the Form API.
 */
@QuarkusTest
class ReplySetApiTest {

    @Test
    void submits_and_gets_a_reply_set() {
        String formLocation = given()
                .contentType(ContentType.JSON)
                .body("""
                        {"title":"Favorite pajs","description":"Survey about pajs"}
                        """)
                .when().post("/forms")
                .then().statusCode(201)
                .extract().header("Location");

        String questionLocation = given()
                .contentType(ContentType.JSON)
                .body("""
                        {"text":"Which paj do you like?","category":"SINGLE_TEXT"}
                        """)
                .when().post(formLocation + "/questions")
                .then().statusCode(201)
                .extract().header("Location");
        String questionId = questionLocation.substring(questionLocation.lastIndexOf('/') + 1);

        String replySetLocation = given()
                .contentType(ContentType.JSON)
                .body("""
                        {"questionId":%s,"replies":[{"text":"Apple pie"}]}
                        """.formatted(questionId))
                .when().log().all().post("/reply-sets")
                .then().log().all().statusCode(201)
                .extract().header("Location");

        given().when().log().all().get(replySetLocation)
                .then().log().all().statusCode(200)
                .body("questionId", equalTo(Integer.valueOf(questionId)))
                .body("replies[0].text", equalTo("Apple pie"));
    }
}
