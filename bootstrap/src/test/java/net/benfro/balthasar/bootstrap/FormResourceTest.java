package net.benfro.balthasar.bootstrap;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import net.benfro.balthasar.application.FormNotFoundException;
import net.benfro.balthasar.application.port.in.form.AddQuestionUseCase;
import net.benfro.balthasar.application.port.in.form.CreateFormUseCase;
import net.benfro.balthasar.application.port.in.form.GetFormUseCase;
import net.benfro.balthasar.domain.model.FormId;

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
class FormResourceTest {

    @InjectMock
    CreateFormUseCase createForm;

    @InjectMock
    AddQuestionUseCase addQuestion;

    @InjectMock
    GetFormUseCase getForm;

    @Test
    void post_returns_201_with_location() {
        FormId id = FormId.of(1L);
        when(createForm.createForm(any())).thenReturn(id);

        given().contentType(ContentType.JSON)
                .body("""
                        {"title":"Favorite pajs","description":"Survey about pajs"}
                        """)
                .when().post("/forms")
                .then().statusCode(201)
                .header("Location", endsWith("/forms/" + id));
    }

    @Test
    void invalid_request_is_rejected_before_reaching_the_use_case() {
        given().contentType(ContentType.JSON)
                .body("""
                        {"title":""}
                        """)
                .when().post("/forms")
                .then().statusCode(400);

        verifyNoInteractions(createForm);
    }

    @Test
    void unknown_form_gives_404() {
        FormId id = FormId.of(2L);
        when(getForm.getForm(any())).thenThrow(new FormNotFoundException(id));

        given().when().get("/forms/" + id).then().statusCode(404);
    }

    @Test
    void adding_question_to_unknown_form_gives_404() {
        FormId id = FormId.of(3L);
        when(addQuestion.addQuestion(any(), any())).thenThrow(new FormNotFoundException(id));

        given().contentType(ContentType.JSON)
                .body("""
                        {"text":"Which paj?","category":"SINGLE_TEXT"}
                        """)
                .when().post("/forms/" + id + "/questions")
                .then().statusCode(404);
    }
}
