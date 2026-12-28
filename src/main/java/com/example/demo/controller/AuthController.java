package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.LoginResponseDTO;
import com.example.demo.service.AuthService;

import jakarta.servlet.http.HttpSession;

import org.springframework.ui.Model;

@Controller 
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

  @GetMapping("/")
    public String showLoginForm(Model model) {
        model.addAttribute("loginRequest", new LoginRequestDTO());
        return "auth/login";
    }

  @PostMapping("/login")
    public String login(@ModelAttribute LoginRequestDTO request,Model model, HttpSession session) {
        try {
            LoginResponseDTO response = authService.login(request);
            model.addAttribute("utilisateur", response);
            
            String role = response.getRole();
            session.setAttribute("utilisateurId", response.getId());
            
            if (role.equals("MEDECIN")) {
                return "redirect:/medecin/accueil";

            } else if (role.equals("PATIENT")) {
                return "redirect:/patient/accueil";
            }

            model.addAttribute("erreur", "Rôle non reconnu");
            return "auth/login";

        } catch (Exception e) {
            // TODO: handle exception
            model.addAttribute("loginRequest", request);
            model.addAttribute("erreur", e.getMessage());
            return "auth/login";
        }
    }
}