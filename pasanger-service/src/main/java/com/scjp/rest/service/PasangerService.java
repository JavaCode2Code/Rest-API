package com.scjp.rest.service;

import com.scjp.rest.model.Passenger;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;

import java.util.List;

@Path("/passengerservice")
@Produces("application/xml")
@Consumes("application/xml,application/x-www-form-urlencoded")
public interface PasangerService {
    @Path("/passengers")
    @GET
    List<Passenger> getPassengers(@QueryParam("start") int start, @QueryParam("size") int size);

    @Path("/passengers/add")
    @POST
    Passenger addPassenger(Passenger passenger);

    @Path("/passengers")
    @POST
   public void addPassenger(@FormParam("firstName")String firstName, @FormParam("lastName")String lastName, @HeaderParam("agent")String agent, @Context HttpHeaders headers);

}
