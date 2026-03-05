package com.irctc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.irctc.dto.LoginRequestDto;
import com.irctc.dto.RegisterRequestDto;

@RestController
public class AuthController {
	// This controller will handle authentication-related endpoints such as login, registration, etc.
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequestDto loginRequest) {
		
		return ResponseEntity.ok("Login successful");
	}

	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody RegisterRequestDto registerRequest) {
		
		return ResponseEntity.ok("Registration successful");
	}
}
