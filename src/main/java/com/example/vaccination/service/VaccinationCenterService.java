package com.example.vaccination.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.vaccination.entity.VaccinationCenter;

@Service
public interface VaccinationCenterService {

   
    VaccinationCenter createVaccinationCenter(VaccinationCenter vc);
    VaccinationCenter getVaccinationCenterById(int id);
    List<VaccinationCenter> getAllVaccinationCenters();
    VaccinationCenter updateVaccinationCenter(int id, VaccinationCenter vc);
    void deleteVaccinationCenter(int id);
}
