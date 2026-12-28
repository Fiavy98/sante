package com.example.demo.service;

import com.example.demo.entity.Role;
import com.example.demo.repository.RoleRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleService {
    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    // recuperer tous
    public List<Role> getAllRoles() {
        return roleRepository.findAll();

    }

    // recuperer by id
    public Optional<Role> getRoleById(Integer id){
        return roleRepository.findById(id);
    }

    // enregistrer 
    public Role saveRole(Role role){
        return roleRepository.save(role);
    }

    // supprimer 
    public void deleteRole(Integer id){
        roleRepository.deleteById(id);
    }
}
