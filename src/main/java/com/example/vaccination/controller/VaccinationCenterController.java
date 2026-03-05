package com.example.vaccination.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.vaccination.dto.Citizen;
import com.example.vaccination.dto.RequiredResponse;
import com.example.vaccination.entity.VaccinationCenter;
import com.example.vaccination.proxy.CitizenProxy;
import com.example.vaccination.repository.VaccinationCenterRepository;
import com.example.vaccination.service.VaccinationCenterService;
import com.example.vaccination.service.VaccinationCenterServiceImpl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@RestController
@RequestMapping("/vaccination")
public class VaccinationCenterController {

	private final VaccinationCenterService service;
	private final CitizenProxy citizenProxy;
	private final VaccinationCenterRepository repo;

	public VaccinationCenterController(VaccinationCenterService service, CitizenProxy citizenProxy,VaccinationCenterRepository repo) {
		this.repo = repo;
		this.service = new VaccinationCenterServiceImpl(this.repo);
		this.citizenProxy = citizenProxy;
	}
	
	@PostMapping("/save")
	@ResponseStatus(HttpStatus.CREATED)
	public VaccinationCenter create(@RequestBody VaccinationCenter vc) {
		return service.createVaccinationCenter(vc);
	}

	@GetMapping("/get/{id}")
	@ResponseStatus(HttpStatus.OK)
	public VaccinationCenter getById(@PathVariable int id) {
		return service.getVaccinationCenterById(id);
	}

	@GetMapping("/get/all")
	@ResponseStatus(HttpStatus.OK)
	public List<VaccinationCenter> getAll() {
		return service.getAllVaccinationCenters();
	}

	@PutMapping("/update/{id}")
	@ResponseStatus(HttpStatus.OK)
	public VaccinationCenter update(@PathVariable int id, @RequestBody VaccinationCenter vc) {
		return service.updateVaccinationCenter(id, vc);
	}

	@DeleteMapping("/delete/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable int id) {
		service.deleteVaccinationCenter(id);
	}

	@GetMapping("/get/citizens/vacinationCenter/{vaccinationId}")
	@CircuitBreaker(name = "CITIZENSERVICE",fallbackMethod = "fallBackGetAllVaccinationAndCitizens")
//	@Retry(name="myFirstRetry",fallbackMethod = "fallBackGetAllVaccinationAndCitizens")
	@ResponseStatus(HttpStatus.OK)
	public RequiredResponse getAllVaccinationAndCitizens(@PathVariable int vaccinationId) {
		VaccinationCenter vc1 = getById(vaccinationId);
		List<Citizen> citizen = citizenProxy.getCitizensByVaccinationId(vaccinationId);
		RequiredResponse rr = new RequiredResponse();
		rr.setCitizen(citizen);
		rr.setVaccination(vc1);
		return rr;
	}
	
	public RequiredResponse fallBackGetAllVaccinationAndCitizens(int vaccinationId,Throwable t) {
		VaccinationCenter vc = getById(vaccinationId);
		RequiredResponse rr = new RequiredResponse();
		rr.setVaccination(vc);
		rr.setCitizen(Collections.emptyList());
		String errorMessage = "Citizen service is down: " + t.getMessage().hashCode();
	    rr.setMessage(errorMessage);  // Assuming your RequiredResponse class has a 'message' field
		return rr;
	}
}
