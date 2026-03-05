package com.irctc.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Table(name = "users")
@Entity
@Data
public class User {
	String email;
	String name;
	String password;
	Date dateOfBirth;
}
