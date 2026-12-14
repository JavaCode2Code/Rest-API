package com.scjp.rest.restwsasync.service;

import com.scjp.rest.restwsasync.model.Check;
import com.scjp.rest.restwsasync.model.ChecksList;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.container.AsyncResponse;
import jakarta.ws.rs.container.Suspended;

@Path("/checkprocessservice")
public interface CheckProcessor {
    @Path("/check")
    @POST
   public void processCheck(@Suspended AsyncResponse asyncResponse, ChecksList checksList);
}
