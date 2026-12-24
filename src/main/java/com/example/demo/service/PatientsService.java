package com.example.demo.service;

import com.example.demo.entity.Patients;
import com.example.demo.repository.PatientsRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientsService {
    private final PatientsRepository patientsRepository;

    public PatientsService(PatientsRepository patientsRepository) {
        this.patientsRepository = patientsRepository;
    }

    public List<Patients> getAllPatients() {
        return patientsRepository.findAll();
    }

    // recuperer by id
    public Optional<Patients> getPatientById(Integer id){
        return patientsRepository.findById(id);
    }

    // enregistrer 
    public Patients savePatient(Patients Patients){
        return patientsRepository.save(Patients);
    }

    // supprimer 
    public void deletePatient(Integer id){
        patientsRepository.deleteById(id);
    }

    public Optional<Patients> getPatientByUtilisateurId(Integer utilisateurId) {
        return patientsRepository.findByUtilisateurId(utilisateurId);
    }

    
}
