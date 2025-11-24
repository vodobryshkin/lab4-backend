package com.vdska.lab4backend.resource;

import com.vdska.lab4backend.aop.logging.LoggedClass;
import com.vdska.lab4backend.aop.security.AuthRequired;
import com.vdska.lab4backend.dto.request.AddPointRequest;
import com.vdska.lab4backend.dto.request.GetHitsPageRequest;
import com.vdska.lab4backend.dto.response.AddPointResponse;
import com.vdska.lab4backend.dto.response.GetHitsAmountResponse;
import com.vdska.lab4backend.dto.response.GetHitsPageResponse;
import com.vdska.lab4backend.service.hits.HitsService;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;

/**
 * Веб-ресурс для реализации функциональности, связанной с работой с попаданиями пользователй точек на координатную плоскость.
 */
@Path("/hits")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@LoggedClass
@AuthRequired
public class HitsResource {
    @Inject
    @Named("hitsService")
    private HitsService hitsService;

    @Context
    SecurityContext securityContext;

    @POST
    public Response addHit(AddPointRequest addPointRequest) {
        AddPointResponse addPointResponse = hitsService.addPoint(
                securityContext.getUserPrincipal().getName(),
                addPointRequest);

        return Response.status(addPointResponse.getCode())
                .entity(addPointResponse)
                .build();
    }

    @GET
    public Response getHits(@BeanParam GetHitsPageRequest getHitsPageRequest) {
        GetHitsPageResponse getHitsPageResponse = hitsService.getPageOfHits(
                securityContext.getUserPrincipal().getName(),
                getHitsPageRequest);

        return Response.status(getHitsPageResponse.getCode())
                .entity(getHitsPageResponse)
                .build();
    }

    @GET
    @Path("/amount")
    public Response getHitsAmount() {
        GetHitsAmountResponse getHitsAmountResponse = hitsService.getHitsAmount(
                securityContext.getUserPrincipal().getName());

        return Response.status(getHitsAmountResponse.getCode())
                .entity(getHitsAmountResponse)
                .build();
    }
}