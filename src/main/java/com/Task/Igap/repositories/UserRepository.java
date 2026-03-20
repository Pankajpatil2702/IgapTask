package com.Task.Igap.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task.Igap.entities.User;
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

	Boolean existsByEmail(String email);
	
	Optional<User> findByEmail(String email);
	
	Boolean existsByMobileNo(Long mobileNo);

}
