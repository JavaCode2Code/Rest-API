package com.scjp.rest.service;

import com.scjp.rest.model.Patient;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PatientServiceImpl implements PatientService {

    Map<Long, Patient> patientMap = new HashMap<>();
    int currentId = 100;

    public PatientServiceImpl() {
        init();
    }

    void init() {
        Patient patient = new Patient();
        patient.setId(currentId);
        patient.setName("Mike");
        patientMap.put(patient.getId(), patient);
    }

    @Override
    public List<Patient> getPatients() {

        Collection<Patient> result = patientMap.values();
        return new ArrayList<>(result);
    }

    @Override
    public Patient getPatient(Long id) {
        if (patientMap.get(id) == null) {
            throw new NumberFormatException();
        }
        return patientMap.get(id);
    }

    @Override
    public Response createPatient(Patient patient) {
        patient.setId(++currentId);
        patientMap.put(patient.getId(), patient);
        return Response.ok(patient).build();
    }

    @Override
    public Response updatePatient(Patient patient) {
        Patient currentPatient = patientMap.get(patient.getId());
        Response response;
        if (currentPatient != null) {
            patientMap.put(patient.getId(), patient);
            response=   Response.ok(patient).build();
        }
        else{
            response=Response.notModified().build();
        }
        return response;
    }

    @Override
    public Response headPatients() {
        return Response.ok().build();
    }

    @Override
    public Response patchPatient(Patient patient) {
        Patient currentPatient = patientMap.get(patient.getId());
        if (currentPatient == null) {
            return Response.notModified().build();
        }

        if (patient.getName() != null) {
            currentPatient.setName(patient.getName());
        }
        return Response.ok(currentPatient).build();
    }

    @Override
    public Response optionsPatients() {
        return Response.ok()
                .header("Allow", "GET, POST, PUT, PATCH, DELETE, HEAD, OPTIONS")
                .build();
    }

    @Override
    public Response deletePatient(Long id) {
        Patient patient=patientMap.get(id);

        Response response;
        if (patient != null) {
            patientMap.remove(id);
            response=Response.ok(patient).build();
        }
        else{
            response=Response.notModified().build();
        }

        return response;
    }
}
