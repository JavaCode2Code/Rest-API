package com.scjp.rest.repository;

import com.scjp.rest.model.ClinicalData;
import com.scjp.rest.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClinicalDataRepository extends JpaRepository<ClinicalData,Integer> {
}
