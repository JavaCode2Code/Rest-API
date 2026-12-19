package com.scjp.rest.endpoint;

import com.scjp.rest.dto.ClinicalDataRequest;
import com.scjp.rest.model.ClinicalData;
import com.scjp.rest.model.Patient;
import com.scjp.rest.repository.ClinicalDataRepository;
import com.scjp.rest.repository.PatientRepository;
import jakarta.ws.rs.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Produces("application/json")
@Consumes("application/json")
@Path("/api")
public class ClinicalDataService {
    @Autowired
    private ClinicalDataRepository dataRepository;
    @Autowired
    private PatientRepository patientRepository;

    @GET
    @Path("/clinicals")
    public List<ClinicalData> getClinical() {
        return dataRepository.findAll();
    }


@Path("/clinicals")
@POST
    public ClinicalData saveClinicalData(ClinicalDataRequest dataRequest) {
    Patient patient = patientRepository.findById(dataRequest.getPatientId())
            .orElseThrow(() -> new NotFoundException("Patient not found"));
    ClinicalData clinicalData = new ClinicalData();
    clinicalData.setPatient(patient);
    clinicalData.setComponentName(dataRequest.getComponentName());
    clinicalData.setComponentValue(dataRequest.getComponentValue());
    return dataRepository.save(clinicalData);
}



}
