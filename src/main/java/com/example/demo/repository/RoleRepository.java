package com.example.demo.repository;

import com.example.demo.entity.Patients;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Patients, Integer> {
    
}
