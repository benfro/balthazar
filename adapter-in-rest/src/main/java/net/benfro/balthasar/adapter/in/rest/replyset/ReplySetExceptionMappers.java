package net.benfro.balthasar.adapter.in.rest.replyset;

import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;
import net.benfro.balthasar.application.ReplySetNotFoundException;
import net.benfro.balthasar.domain.model.DomainException;

/**
 * Translates application and domain exceptions into HTTP. This is the only place that knows about status codes.
 */
public class ReplySetExceptionMappers {

    @ServerExceptionMapper
    public RestResponse<ErrorResponse> notFound(ReplySetNotFoundException e) {
        return RestResponse.status(Response.Status.NOT_FOUND, new ErrorResponse(e.getMessage()));
    }

    @ServerExceptionMapper
    public RestResponse<ErrorResponse> ruleViolation(DomainException e) {
        return RestResponse.status(Response.Status.BAD_REQUEST, new ErrorResponse(e.getMessage()));
    }
}
