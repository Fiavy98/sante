package com.example.demo.controller;

import com.example.demo.entity.Patients;
import com.example.demo.service.PatientsService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PatientController {
    private final PatientsService patientsService;


    public PatientController(PatientsService patientsService) {
        this.patientsService = patientsService;
    }

      @GetMapping("/patient/accueil")
      public String dashboard(HttpSession session, Model model) {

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
}
