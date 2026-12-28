package com.example.demo.controller;

import com.example.demo.entity.Patients;
import com.example.demo.service.PatientsService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PatientController {
    private final PatientsService patientsService;


    public PatientController(PatientsService patientsService) {
        this.patientsService = patientsService;
    }

    @GetMapping("/patient/accueil")
    public String accueil(HttpSession session, Model model) {

        Integer utilisateurId = (Integer) session.getAttribute("utilisateurId");

        if (utilisateurId == null) {
            return "redirect:/login";
        }

        Patients patient = patientsService
                .getPatientByUtilisateurId(utilisateurId)
                .orElseThrow(() -> new RuntimeException("Patient introuvable"));

        model.addAttribute("patient", patient);

        return "patient/accueil";
    }

    @PostMapping("/patient/supprimer/{id}")
    public String supprimer(@PathVariable Integer id,  RedirectAttributes redirectAttributes) {

        patientsService.deletePatient(id);
        
        redirectAttributes.addFlashAttribute(
        "success",
        "Suppression effectuée avec succès !"
        );

        return "redirect:/login";
    }

    @GetMapping("/patient/modifier")
    public String modifier(HttpSession session, Model model) {

        Integer utilisateurId = (Integer) session.getAttribute("utilisateurId");

        Patients patient = patientsService
                .getPatientByUtilisateurId(utilisateurId)
                .orElseThrow(() -> new RuntimeException("Patient introuvable"));

        model.addAttribute("patient", patient);

        return "patient/modifier";
    }

    @PostMapping("/patient/modifier/{id}")
    public String modifier(@PathVariable Integer id, @ModelAttribute Patients patient,RedirectAttributes redirectAttributes) {

        patientsService.updatePatient(id,patient);
        
        redirectAttributes.addFlashAttribute(
        "success",
        "Modification effectuée avec succès !"
        );

        return "redirect:/patient/accueil";
    }
}
