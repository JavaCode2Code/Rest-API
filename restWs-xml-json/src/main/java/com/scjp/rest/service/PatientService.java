package com.scjp.rest.service;

import com.scjp.rest.model.Patient;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

import java.util.List;
@Consumes("application/xml,application/json")
@Produces("application/xml,application/json")
@Path("/patientService")
public interface PatientService {

    @Path("/patients")
    @GET
    List<Patient> getPatients();

    @Path("/patients/{id}")
    @GET
    Patient getPatient(@PathParam("id") Long id);
    @Path("/patients")
    @POST
    Response createPatient(Patient patient);

    @Path("/patients")
    @PUT
    Response updatePatient(Patient patient);

    @Path("/patients")
    @HEAD
    Response headPatients();

    @Path("/patients")
    @PATCH
    Response patchPatient(Patient patient);

    @Path("/patients")
    @OPTIONS
    Response optionsPatients();

    @Path("/patient/{id}")
    @DELETE
    Response deletePatient(@PathParam("id") Long id);


}
