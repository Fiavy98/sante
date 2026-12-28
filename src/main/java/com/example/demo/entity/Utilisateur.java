package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "utilisateur")
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 150)
    private String email;


    @Column(name = "mot_de_passe", nullable = false, length = 255)
    private String mdp;

    @ManyToOne
    @JoinColumn(name = "id_role", nullable = false)
    private Role role;

    @Column(name = "date_creation", nullable = false,   insertable = false, updatable = false)
    private LocalDateTime dateCreation;

    @OneToOne(mappedBy = "utilisateur")
    private Patients patient;

    @OneToOne(mappedBy = "utilisateur")
    private Medecins medecin;

    @PrePersist
    public void prePersist() {
        this.dateCreation = LocalDateTime.now();
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMdp() {
        return this.mdp;
    }

    public void setMdp(String mdp) {
        this.mdp = mdp;
    }

    public Role getRole() {
        return this.role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public LocalDateTime getDateCreation() {
        return this.dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Patients getPatient() {
        return this.patient;
    }

    public void setPatient(Patients patient) {
        this.patient = patient;
    }

    // Getter et Setter de Medecin
    public Medecins getMedecin() {
        return this.medecin;
    }

    public void setMedecin(Medecins medecin) {
        this.medecin = medecin;
    }


}
