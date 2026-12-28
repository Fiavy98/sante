package com.example.demo.service;

import com.example.demo.entity.Patients;
import com.example.demo.repository.PatientsRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatientsService {
    private final PatientsRepository patientsRepository;

    public PatientsService(PatientsRepository patientsRepository) {
        this.patientsRepository = patientsRepository;
    }

    public List<Patients> getAllPatients() {
        return patientsRepository.findAll();
    }

    public Optional<Patients> getPatientById(Integer id){
        return patientsRepository.findById(id);
    }

    public Patients savePatient(Patients Patients){
        return patientsRepository.save(Patients);
    }

   @Transactional
    public void deletePatient(Integer id) {
        Patients patient = patientsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient introuvable"));

        if (patient.getUtilisateur() != null) {
            patient.getUtilisateur().setPatient(null);
        }

        patientsRepository.delete(patient);
    }

    public Optional<Patients> getPatientByUtilisateurId(Integer utilisateurId) {
        return patientsRepository.findByUtilisateurId(utilisateurId);
    }

    @Transactional
    public Patients updatePatient(Integer id, Patients nouvellesDonnees) {

        Patients patient = patientsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient introuvable"));

        patient.setNom(nouvellesDonnees.getNom());
        patient.setPrenom(nouvellesDonnees.getPrenom());
        patient.setDateNaissance(nouvellesDonnees.getDateNaissance());
        patient.setSexe(nouvellesDonnees.getSexe());
        patient.setTelephone(nouvellesDonnees.getTelephone());
        patient.setAdresse(nouvellesDonnees.getAdresse());

        return patientsRepository.save(patient);
    }
    
}
