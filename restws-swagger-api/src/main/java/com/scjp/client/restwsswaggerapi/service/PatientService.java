package com.scjp.client.restwsswaggerapi.service;

import com.scjp.client.restwsswaggerapi.model.Patient;
import com.scjp.client.restwsswaggerapi.model.Prescription;
import com.scjp.client.restwsswaggerapi.model.Medicine;
import io.swagger.annotations.Api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

@Api
@Path("/")
@Produces({ "application/xml", "application/json" })
public interface PatientService {

	@GET
	@Path("/patients/{id}/")
	public abstract Patient getPatient(@PathParam("id") String id);
	@PUT
	@Path("/patients/")
	public abstract Response updatePatient(Patient patient);

	@POST
	@Path("/patients/")
	public abstract Response addPatient(Patient patient);

	@DELETE
	@Path("/patients/{id}/")
	public abstract Response deletePatients(@PathParam("id") String id);

	@GET
	@Path("/prescriptions/{id}/")
	public abstract Prescription getPrescription(@PathParam("id") String prescriptionId);

	@GET
	@Path("/prescriptions/{prescriptionId}/medicines/{medicineId}/")
	public abstract Medicine getMedicine(
			@PathParam("prescriptionId") String prescriptionId,
			@PathParam("medicineId") String medicineId);

}