package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "dossiers_medicaux")
public class DossiersMedicaux {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "patient_id", nullable = false, unique = true)
    private Patients patient;

    @ManyToOne
    @JoinColumn(name = "medecin_utilisateur_id", nullable = false)
    private Utilisateur medecinUtilisateur;

    @Column(name = "groupe_sanguin", nullable = false, length = 10)
    private String groupeSanguin;

    @Column(columnDefinition = "TEXT")
    private String allergies;

    @Column(name = "antecedents_medicaux", columnDefinition = "TEXT")
    private String antecedentsMedicaux;

    @Column(name = "date_creation", nullable = false, updatable = false)
    private LocalDateTime dateCreation;

    @Column(name = "date_modification", nullable = false)
    private LocalDateTime dateModification;


    // Constructeur vide
    public DossiersMedicaux() {
    }


    // Getter et Setter de id
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    // Getter et Setter de patient
    public Patients getPatient() {
        return patient;
    }

    public void setPatient(Patients patient) {
        this.patient = patient;
    }


    // Getter et Setter de medecinUtilisateur
    public Utilisateur getMedecinUtilisateur() {
        return medecinUtilisateur;
    }

    public void setMedecinUtilisateur(Utilisateur medecinUtilisateur) {
        this.medecinUtilisateur = medecinUtilisateur;
    }


    public String getGroupeSanguin() {
        return groupeSanguin;
    }

    public void setGroupeSanguin(String groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }


    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }


    public String getAntecedentsMedicaux() {
        return antecedentsMedicaux;
    }

    public void setAntecedentsMedicaux(String antecedentsMedicaux) {
        this.antecedentsMedicaux = antecedentsMedicaux;
    }


    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }


    public LocalDateTime getDateModification() {
        return dateModification;
    }

    public void setDateModification(LocalDateTime dateModification) {
        this.dateModification = dateModification;
    }


    @PrePersist
    public void prePersist() {
        LocalDateTime maintenant = LocalDateTime.now();

        dateCreation = maintenant;
        dateModification = maintenant;
    }


    @PreUpdate
    public void preUpdate() {
        dateModification = LocalDateTime.now();
    }
}