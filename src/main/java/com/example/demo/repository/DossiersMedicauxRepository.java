package com.example.demo.repository;


import com.example.demo.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DossiersMedicauxRepository extends JpaRepository<DossiersMedicaux, Integer> {
    DossiersMedicaux findByPatientId(Integer patientId);
}
