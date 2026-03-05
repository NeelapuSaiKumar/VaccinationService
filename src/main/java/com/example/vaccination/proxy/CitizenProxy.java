package com.example.vaccination.proxy;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.vaccination.dto.Citizen;

@FeignClient(name="CITIZENSERVICE",url = "http://localhost:8762/citizens")
public interface CitizenProxy {
	@GetMapping("/vaccination/{vaccinationId}")
	public List<Citizen> getCitizensByVaccinationId(@PathVariable int vaccinationId);
}
