package com.irctc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.irctc.model.User;

public interface UsersRepository extends JpaRepository<User, String> {
	// This interface will handle database operations related to users such as saving user details, finding users by email, etc.
}
