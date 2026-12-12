package com.scjp.rest.service;

import com.scjp.rest.model.Patient;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Service;
import org.springframework.web.service.annotation.PutExchange;

import java.util.List;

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
