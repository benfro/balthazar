package net.benfro.balthasar.adapter.in.rest.form;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import net.benfro.balthasar.application.port.in.form.AddQuestionUseCase;
import net.benfro.balthasar.application.port.in.form.CreateFormUseCase;
import net.benfro.balthasar.application.port.in.form.GetFormUseCase;
import net.benfro.balthasar.domain.model.FormId;
import net.benfro.balthasar.domain.model.QuestionId;

import java.net.URI;

/**
 * Thin: map the request, call the port, map the result. No business logic here.
 */
@Path("/forms")
@Produces(MediaType.APPLICATION_JSON)
@RequiredArgsConstructor
@Tag(name = "Forms")
public class FormResource {

    private final CreateFormUseCase createForm;
    private final AddQuestionUseCase addQuestion;
    private final GetFormUseCase getForm;
    private final FormRestMapper mapper;

    @POST
    @Operation(summary = "Create a form")
    @APIResponse(responseCode = "201", description = "Form created; Location header points at it")
    public Response create(@Valid @NotNull CreateFormRequest request) {
        FormId id = createForm.createForm(mapper.toCommand(request));
        return Response.created(URI.create("/forms/" + id)).build();
    }

    @POST
    @Path("/{id}/questions")
    @Operation(summary = "Add a question to a form")
    @APIResponse(responseCode = "201", description = "Question added; Location header points at it")
    @APIResponse(responseCode = "404", description = "No form with this id")
    public Response addQuestion(@PathParam("id") Long id, @Valid @NotNull AddQuestionRequest request) {
        QuestionId questionId = addQuestion.addQuestion(new FormId(id), mapper.toCommand(request));
        return Response.created(URI.create("/forms/" + id + "/questions/" + questionId)).build();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get a form by id")
    @APIResponse(responseCode = "200", description = "Form found")
    @APIResponse(responseCode = "404", description = "No form with this id")
    public FormResponse get(@PathParam("id") Long id) {
        return mapper.toResponse(getForm.getForm(new FormId(id)));
    }
}
