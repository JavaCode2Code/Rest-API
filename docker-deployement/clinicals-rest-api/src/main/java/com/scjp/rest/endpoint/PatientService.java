package com.scjp.rest.endpoint;

import com.scjp.rest.model.ClinicalData;
import com.scjp.rest.model.Patient;
import com.scjp.rest.repository.PatientRepository;
import jakarta.ws.rs.*;
import org.apache.cxf.rs.security.cors.CrossOriginResourceSharing;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;


@Consumes("application/json")
@Produces("application/json")
@Path("/api")
@CrossOriginResourceSharing(allowAllOrigins = true)
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @GET
    @Path("/patients")
    public List<Patient> getPatients() {
        return patientRepository.findAll();
    }

    @POST
    @Path("/patients")
    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    @GET
    @Path("/patients/{id}")
    public Patient getPatients(@PathParam("id") Integer id) {
        return patientRepository.findById(id).orElseThrow(() -> new NotFoundException("Patient not found"));
    }

    @DELETE
    @Path("/patients/{id}")
    public void deletePatients(@PathParam("id") Integer id) {
        patientRepository.deleteById(id);
    }

    @PUT
    @Path("/patients/{id}")
    public Patient updatePatient(@PathParam("id") Integer id, Patient patient) {
        Patient existing = patientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Patient not found"));
        existing.setFirstName(patient.getFirstName());
        existing.setLastName(patient.getLastName());
        existing.setAge(patient.getAge());
        return patientRepository.save(existing);
    }

    @GET
    @Path("/patients/analyze/{id}")
    public Patient analyze(@PathParam("id") int id) {
        Patient patient = patientRepository.findById(id).get();
        List<ClinicalData> clinicalData = new ArrayList<>(patient.getClinicalDataList());
        for (ClinicalData eachEntry : clinicalData) {
            if (eachEntry.getComponentName().equals("hw")) {
                String[] heightAndWeight = eachEntry.getComponentValue().split("/");
                if (heightAndWeight.length != 2) {
                    System.out.println("Wrong component" + heightAndWeight.length);
                    throw new BadRequestException("Clinical data value for 'hw' must be height/weight");
                }
/*                String height = heightAndWeight[0];
                String weight = heightAndWeight[1];

                float heightInMeter = Float.parseFloat(height) * 0.4536F;
                Float bmi = Float.parseFloat(weight) / (heightInMeter * heightInMeter);*/
                float heightInches;
                float weightPounds;
                try {
                    heightInches = Float.parseFloat(heightAndWeight[0]);
                    weightPounds = Float.parseFloat(heightAndWeight[1]);
                } catch (NumberFormatException exception) {
                    throw new BadRequestException("Clinical data value for 'hw' must contain numeric height/weight values");
                }
                float heightInMeters = heightInches * 0.0254F;
                float weightInKilograms = weightPounds * 0.45359237F;
                Float bmi = weightInKilograms / (heightInMeters * heightInMeters);

                ClinicalData bmiData = new ClinicalData();
                bmiData.setComponentName("bmi");
                bmiData.setComponentValue(bmi.toString());
                patient.getClinicalDataList().add(bmiData);
            }
        }
        return patient;
    }
}
