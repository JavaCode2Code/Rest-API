package com.scjp.rest.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public class ClinicalDataRequest
{
    private int patientId;
    private String componentName;
    private String componentValue;

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getComponentName() {
        return componentName;
    }

    @JsonAlias("componetName")
    public void setComponentName(String componentName) {
        this.componentName = componentName;
    }

    public String getComponentValue() {
        return componentValue;
    }

    @JsonAlias("componetValue")
    public void setComponentValue(String componentValue) {
        this.componentValue = componentValue;
    }
}
