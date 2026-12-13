package com.scjp.restclient;

import com.scjp.restclient.dto.Patient;
import jakarta.ws.rs.client.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


public class RestClientApp {
    private static final String PATIENT_SERVICE_URL = "http://localhost:8080/restws/services/patientService";
    private static final String PATIENT = "patients";

    public static void main(String[] args) {
        Client client = ClientBuilder.newClient();
        WebTarget target = client.target(PATIENT_SERVICE_URL).path("/patients/{id}").resolveTemplate("id", 101);
        // target.resolveTemplate("id",100);
        Invocation.Builder builder = target.request();
        Patient patient = builder.get(Patient.class);
        System.out.println(patient.getId());
        System.out.println(patient.getName());

        //update resource
        patient.setName("Sohan");
        WebTarget putTarget = client.target(PATIENT_SERVICE_URL).path(PATIENT);
        Response updateResponse = putTarget.request().put(Entity.entity(patient, MediaType.APPLICATION_XML));
        System.out.println(updateResponse.getStatus());
        updateResponse.close();
        //create resource
        Patient newPatient = new Patient();
        newPatient.setName("Johny");
        WebTarget postTarget = client.target(PATIENT_SERVICE_URL).path(PATIENT);
        Patient postResponse = postTarget.request().post(Entity.entity(newPatient, MediaType.APPLICATION_XML), Patient.class);
        System.out.println("Created Patient :  " + postResponse);
        // delete resource
        WebTarget deleteTarget = client.target(PATIENT_SERVICE_URL)
                .path("/patient")
                .path("/{id}")
                .resolveTemplate("id", 102);
        String deletePayload = "{ \"id\": 102,\n" +
                "        \"name\": \"Dani\"}";
        Response deleteResponse = deleteTarget.request().
                build("DELETE", Entity.json(deletePayload))
                .invoke();

        System.out.println("Delete status: " + deleteResponse.getStatus());
        deleteResponse.close();
        client.close();
    }
}
