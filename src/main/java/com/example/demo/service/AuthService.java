package com.example.demo.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.demo.entity.Utilisateur;
import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.LoginResponseDTO;

@Service
public class AuthService {
    private final UtilisateurService utilisateurService;
    private final BCryptPasswordEncoder passwordEncoder;
    

    public AuthService(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }


    public LoginResponseDTO login(LoginRequestDTO request) {
        Optional<Utilisateur> resultat = utilisateurService.getUtilisateurByEmail(request.getEmail());
        
        if (resultat.isEmpty()) {
            throw new RuntimeException("Email ou mot de passe incorrect");
        }

        Utilisateur utilisateur = resultat.get();

        // Vérifier le mot de passe
        if (!passwordEncoder.matches(
                request.getMotDePasse(),
                utilisateur.getMdp())) {

            throw new RuntimeException("Email ou mot de passe incorrect");
        }

        // Les information de la reponse 
        LoginResponseDTO response = new LoginResponseDTO();

        response.setId(utilisateur.getId());
        response.setEmail(utilisateur.getEmail());
        response.setRole(utilisateur.getRole().getLibelle());

        return response;

    }
}
