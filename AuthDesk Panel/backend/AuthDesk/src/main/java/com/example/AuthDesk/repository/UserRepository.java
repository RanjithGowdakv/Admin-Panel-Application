package com.example.AuthDesk.repository;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.AuthDesk.entity.Role;
import com.example.AuthDesk.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

	boolean existsByRole(Role roleAdmin);

	boolean existsByUsername(String username);

	boolean existsByEmail(String email);

	Optional<User> findByEmailIgnoreCase(String email);

	Optional<User> findByUsername(String username);

	List<User> findByFirstNameIgnoreCase(String firstName);

	List<User> findByLastNameIgnoreCase(String lastName);

	List<User> findByEmail(String email);

	User findByUsernameIgnoreCase(String username);
}
	




