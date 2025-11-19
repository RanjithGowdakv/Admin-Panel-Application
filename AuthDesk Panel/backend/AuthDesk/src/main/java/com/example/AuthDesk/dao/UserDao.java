package com.example.AuthDesk.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.AuthDesk.dto.SearchUserDto;
import com.example.AuthDesk.dto.UserDto;
import com.example.AuthDesk.entity.Role;
import com.example.AuthDesk.entity.User;
import com.example.AuthDesk.exception.DataNotFoundException;
import com.example.AuthDesk.repository.UserRepository;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class UserDao {
	
	UserRepository userRepository;

	public boolean isAdminExist() {
		
		return userRepository.existsByRole(Role.ROLE_ADMIN);
	}

	public boolean isUsernameUnique(String username) {
		// TODO Auto-generated method stub
		return !userRepository.existsByUsername(username);
	}

	public boolean isEmailUnique(String email) {
		// TODO Auto-generated method stub
		return !userRepository.existsByEmail(email);
	}

	public User saveUser(User admin) {
		// TODO Auto-generated method stub
		return userRepository.save(admin);
	}

	public User findByEmail(String email) {
		return userRepository.findByEmailIgnoreCase(email).orElseThrow(()->new DataNotFoundException("Email Doesnot Exist"));
	}

	public boolean existsByUsername(String username) {
		// TODO Auto-generated method stub
		return userRepository.existsByUsername(username);
	}

	public boolean existsByEmail(String email) {
		// TODO Auto-generated method stub
		return userRepository.existsByEmail(email);
	}

	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	public List<User> searchUsers(@Valid SearchUserDto searchuserDto) {
		if (searchuserDto.getId()!= null) {
            User user = userRepository.findById(searchuserDto.getId()).orElseThrow(() -> new DataNotFoundException("User not found with ID: " + searchuserDto.getId()));
            return List.of(user);
        }

        if (searchuserDto.getUsername() != null && !searchuserDto.getUsername().isBlank()) {
            Optional<User> user = userRepository.findByUsername(searchuserDto.getUsername());
            if (user.isEmpty())
                throw new DataNotFoundException("User not found with username: " + searchuserDto.getUsername());
            return List.of(user.get());
        }

        if (searchuserDto.getEmail() != null && !searchuserDto.getEmail().isBlank()) {
            List<User> user = userRepository.findByEmail(searchuserDto.getEmail());
            if (user.isEmpty())
                throw new DataNotFoundException("User not found with email: " + searchuserDto.getEmail());
            return user;
        }


        if (searchuserDto.getFirstName() != null) {
            List<User> users = userRepository.findByFirstNameIgnoreCase(searchuserDto.getFirstName());
            if (users.isEmpty())
                throw new DataNotFoundException("No users found with first name: " + searchuserDto.getFirstName());
            return users;
        }

        if (searchuserDto.getLastName() != null) {
            List<User> users = userRepository.findByLastNameIgnoreCase(searchuserDto.getLastName());
            if (users.isEmpty())
                throw new DataNotFoundException("No users found with last name: " + searchuserDto.getLastName());
            return users;
        }

        
        return  new ArrayList<>();
	}

	public User findByUsername(String username) {
		// TODO Auto-generated method stub
		return userRepository.findByUsernameIgnoreCase(username);
	}

	

	


}
