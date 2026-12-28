package com.example.demo.controller;

import com.example.demo.entity.DossiersMedicaux;
import com.example.demo.entity.Medecins;
import com.example.demo.entity.Patients;
import com.example.demo.service.DossiersMedicauxService;
import com.example.demo.service.MedecinsService;
import com.example.demo.service.PatientsService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class MedecinController {
    private final MedecinsService medecinService;
    private  final PatientsService patientService;
    private  final DossiersMedicauxService dossiersMedicauxService;



    public MedecinController(MedecinsService medecinService,PatientsService patientService,DossiersMedicauxService dossiersMedicauxService){
        this.medecinService=medecinService;
        this.patientService=patientService;
        this.dossiersMedicauxService=dossiersMedicauxService;

    }

    @GetMapping("/medecin/accueil")
    public String accueil(HttpSession session, Model model){
        Integer utilisateurId = (Integer) session.getAttribute("utilisateurId");
        // returner le medecin si son idUtilisateur est ce lui la 
        Medecins medecin  = medecinService.findByUtilisateurId(utilisateurId)
                            .orElseThrow(() -> new RuntimeException("Médecin introuvable"));

        List<Patients> lsPatient = patientService.getAllPatients();
       
        model.addAttribute("medecin", medecin);
        model.addAttribute("listePatient", lsPatient);


        return "medecin/accueil";
    }

    @GetMapping("/medecin/patients/{id}")
    public String detailPatient(@PathVariable Integer id, Model model) {
        Patients p = patientService.getPatientById(id).orElseThrow(() -> new RuntimeException("Patient introuvable"));
        DossiersMedicaux doss = dossiersMedicauxService.findByPatientId(p.getId());

        model.addAttribute("patient", p);
        model.addAttribute("doss", doss);

        return "medecin/detail-patient";

    }


}
