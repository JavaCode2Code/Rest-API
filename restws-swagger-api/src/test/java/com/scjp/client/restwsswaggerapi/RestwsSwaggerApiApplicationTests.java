package com.scjp.client.restwsswaggerapi;

import com.scjp.client.restwsswaggerapi.model.Patient;
import com.scjp.client.restwsswaggerapi.model.Prescription;
import com.scjp.client.restwsswaggerapi.service.PatientServiceImpl;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

@SpringBootTest
class RestwsSwaggerApiApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void returnsInitialPatient() {
        PatientServiceImpl service = new PatientServiceImpl();

        Patient patient = service.getPatient("123");

        assertNotNull(patient);
        assertEquals(123, patient.getId());
        assertEquals("John", patient.getName());
    }

    @Test
    void addsAndDeletesPatient() {
        PatientServiceImpl service = new PatientServiceImpl();
        Patient patient = new Patient();
        patient.setName("Bharath");

        Response addResponse = service.addPatient(patient);
        Patient addedPatient = (Patient) addResponse.getEntity();
        assertEquals(Response.Status.OK.getStatusCode(), addResponse.getStatus());
        assertEquals(124, addedPatient.getId());

        Response deleteResponse = service.deletePatients("124");
        assertEquals(Response.Status.OK.getStatusCode(), deleteResponse.getStatus());
        assertNull(service.getPatient("124"));
    }

    @Test
    void updatesExistingPatient() {
        PatientServiceImpl service = new PatientServiceImpl();
        Patient patient = new Patient();
        patient.setId(123);
        patient.setName("John Updated");

        Response response = service.updatePatient(patient);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertEquals("John Updated", service.getPatient("123").getName());
    }

    @Test
    void returnsNotModifiedForMissingPatientUpdatesAndDeletes() {
        PatientServiceImpl service = new PatientServiceImpl();
        Patient patient = new Patient();
        patient.setId(999);
        patient.setName("Missing");

        assertEquals(
                Response.Status.NOT_MODIFIED.getStatusCode(),
                service.updatePatient(patient).getStatus());
        assertEquals(
                Response.Status.NOT_MODIFIED.getStatusCode(),
                service.deletePatients("999").getStatus());
    }

    @Test
    void returnsPrescriptionAndMedicine() {
        PatientServiceImpl service = new PatientServiceImpl();

        Prescription prescription = service.getPrescription("223");

        assertNotNull(prescription);
        assertEquals(223, prescription.getId());
        assertEquals("prescription 223", prescription.getDescription());
        assertEquals(323, service.getMedicine("223", "323").getId());
    }

}
