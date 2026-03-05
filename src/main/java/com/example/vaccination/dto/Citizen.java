package com.example.vaccination.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class Citizen {

	private int citizenId;
	private String citizenName;
	private int vaccinationId;
}
