package com.example.vaccination.dto;

import java.util.List;

import com.example.vaccination.entity.VaccinationCenter;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequiredResponse {

	private VaccinationCenter vaccination;
	private List<Citizen> citizen;
	private String message;
}
