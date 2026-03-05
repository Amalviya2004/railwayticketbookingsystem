package com.irctc.dto;

import java.util.Date;

import lombok.Data;

@Data
public class RegisterRequestDto {
	String email;
	String name;
	String password;
	Date dateOfBirth;
}
