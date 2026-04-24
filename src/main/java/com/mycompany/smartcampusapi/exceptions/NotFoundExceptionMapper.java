package com.mycompany.smartcampusapi.exceptions;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class NotFoundExceptionMapper implements ExceptionMapper<javax.ws.rs.NotFoundException> {

    @Override
    public Response toResponse(javax.ws.rs.NotFoundException exception) {
        String jsonError = "{\"error\": \"The requested resource was not found on this server.\"}";
        return Response.status(Response.Status.NOT_FOUND)
                .entity(jsonError)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}