package com.example.demo.service;

import com.example.demo.entity.*;
import com.example.demo.repository.DossiersMedicauxRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DossiersMedicauxService {
    private final DossiersMedicauxRepository dossiersMedicauxRepository;

    public DossiersMedicauxService(DossiersMedicauxRepository dossiersMedicauxRepository) {
        this.dossiersMedicauxRepository = dossiersMedicauxRepository;
    }

    // recuperer tous
    public List<DossiersMedicaux> getDossiersMedicaux() {
        return dossiersMedicauxRepository.findAll();

    }

    // recuperer by id
    public Optional<DossiersMedicaux> getDossiersMedicauxById(Integer id){
        return dossiersMedicauxRepository.findById(id);
    }

    // enregistrer 
    public DossiersMedicaux saveMedecin(DossiersMedicaux DossiersMedicaux){
        return dossiersMedicauxRepository.save(DossiersMedicaux);
    }

    // supprimer 
    public void deleteMedecin(Integer id){
        dossiersMedicauxRepository.deleteById(id);
    }

    public DossiersMedicaux findByPatientId(Integer patientId){
        return dossiersMedicauxRepository.findByPatientId(patientId);
    }
}
