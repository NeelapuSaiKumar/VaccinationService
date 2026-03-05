package com.example.vaccination.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.vaccination.entity.VaccinationCenter;
import com.example.vaccination.repository.VaccinationCenterRepository;

@Service
public class VaccinationCenterServiceImpl implements VaccinationCenterService {

    private final VaccinationCenterRepository repository;

	public VaccinationCenterServiceImpl(VaccinationCenterRepository repository) {
        this.repository = repository;
    }

    @Override
    public VaccinationCenter createVaccinationCenter(VaccinationCenter vc) {
        return repository.save(vc);
    }

    @Override
    public VaccinationCenter getVaccinationCenterById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vaccination center not found with ID " + id));
    }

    @Override
    public List<VaccinationCenter> getAllVaccinationCenters() {
        return repository.findAll();
    }

    @Override
    public VaccinationCenter updateVaccinationCenter(int id, VaccinationCenter vc) {
        Optional<VaccinationCenter> existing = repository.findById(id);
        if (existing.isPresent()) {
            VaccinationCenter updated = existing.get();
            updated.setVaccinationCenterName(vc.getVaccinationCenterName());
            return repository.save(updated);
        } else {
            throw new RuntimeException("Vaccination center not found with ID " + id);
        }
    }

    @Override
    public void deleteVaccinationCenter(int id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Vaccination center not found with ID " + id);
        }
        repository.deleteById(id);
    }

}
