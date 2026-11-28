package net.benfro.balthasar.adapter.in.rest.replyset;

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
import net.benfro.balthasar.application.port.in.replyset.GetReplySetUseCase;
import net.benfro.balthasar.application.port.in.replyset.SubmitReplySetUseCase;
import net.benfro.balthasar.domain.model.ReplySetId;

import java.net.URI;

/**
 * Thin: map the request, call the port, map the result. No business logic here.
 */
@Path("/reply-sets")
@Produces(MediaType.APPLICATION_JSON)
@RequiredArgsConstructor
@Tag(name = "Reply sets")
public class ReplySetResource {

    private final SubmitReplySetUseCase submitReplySet;
    private final GetReplySetUseCase getReplySet;
    private final ReplySetRestMapper mapper;

    @POST
    @Operation(summary = "Submit the reply set answering one question")
    @APIResponse(responseCode = "201", description = "Reply set stored; Location header points at it")
    public Response submit(@Valid @NotNull SubmitReplySetRequest request) {
        ReplySetId id = submitReplySet.submitReplySet(mapper.toCommand(request));
        return Response.created(URI.create("/reply-sets/" + id)).build();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get a reply set by id")
    @APIResponse(responseCode = "200", description = "Reply set found")
    @APIResponse(responseCode = "404", description = "No reply set with this id")
    public ReplySetResponse get(@PathParam("id") Long id) {
        return mapper.toResponse(getReplySet.getReplySet(new ReplySetId(id)));
    }
}
