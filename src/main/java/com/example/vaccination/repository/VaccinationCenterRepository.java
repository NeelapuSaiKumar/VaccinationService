package com.example.vaccination.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.vaccination.entity.VaccinationCenter;

public interface VaccinationCenterRepository extends JpaRepository<VaccinationCenter, Integer> {
    // Custom queries can be added here if needed
}
