package com.example.demo.service;

import com.example.demo.entity.*;
import com.example.demo.repository.MedecinsRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedecinsService {
    private final MedecinsRepository medecinsRepository;

    public MedecinsService(MedecinsRepository medecinsRepository) {
        this.medecinsRepository = medecinsRepository;
    }

    // recuperer tous
    public List<Medecins> getAllMedecin() {
        return medecinsRepository.findAll();

    }

    // recuperer by id
    public Optional<Medecins> getMedecinsById(Integer id){
        return medecinsRepository.findById(id);
    }

    // enregistrer 
    public Medecins saveMedecin(Medecins Medecins){
        return medecinsRepository.save(Medecins);
    }

    // supprimer 
    public void deleteMedecin(Integer id){
        medecinsRepository.deleteById(id);
    }

    public Optional<Medecins> findByUtilisateurId(Integer UtilisateurId){
        return medecinsRepository.findByUtilisateurId(UtilisateurId);
    }
}
