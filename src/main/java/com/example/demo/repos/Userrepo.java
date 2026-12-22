package com.example.demo.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.User;

@Repository
public interface Userrepo extends JpaRepository<User,Long>{

	Optional<User> findByUsername(String username);
	
	boolean existsByUsername(String username);

	Optional<User> findById(int id);

	boolean existsById(int id);

	void deleteById(int id);


}
