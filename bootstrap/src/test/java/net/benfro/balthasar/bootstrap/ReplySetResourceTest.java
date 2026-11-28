package net.benfro.balthasar.bootstrap;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import net.benfro.balthasar.application.ReplySetNotFoundException;
import net.benfro.balthasar.application.port.in.replyset.GetReplySetUseCase;
import net.benfro.balthasar.application.port.in.replyset.SubmitReplySetUseCase;
import net.benfro.balthasar.domain.model.ReplySetId;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.endsWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/**
 * Tests the REST adapter in isolation: in-ports are mocked, so only HTTP mapping,
 * validation and error translation are exercised.
 */
@QuarkusTest
class ReplySetResourceTest {

    @InjectMock
    SubmitReplySetUseCase submitReplySet;

    @InjectMock
    GetReplySetUseCase getReplySet;

    @Test
    void post_returns_201_with_location() {
        ReplySetId id = ReplySetId.of(1L);
        when(submitReplySet.submitReplySet(any())).thenReturn(id);

        given().contentType(ContentType.JSON)
                .body("""
                        {"questionId":7,"replies":[{"text":"Apple pie"}]}
                        """)
                .when().post("/reply-sets")
                .then().statusCode(201)
                .header("Location", endsWith("/reply-sets/" + id));
    }

    @Test
    void invalid_request_is_rejected_before_reaching_the_use_case() {
        given().contentType(ContentType.JSON)
                .body("""
                        {"questionId":7,"replies":[]}
                        """)
                .when().post("/reply-sets")
                .then().statusCode(400);

        verifyNoInteractions(submitReplySet);
    }

    @Test
    void unknown_reply_set_gives_404() {
        ReplySetId id = ReplySetId.of(2L);
        when(getReplySet.getReplySet(any())).thenThrow(new ReplySetNotFoundException(id));

        given().when().get("/reply-sets/" + id).then().statusCode(404);
    }
}
