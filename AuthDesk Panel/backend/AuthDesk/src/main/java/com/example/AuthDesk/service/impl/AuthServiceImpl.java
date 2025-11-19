package com.example.AuthDesk.service.impl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.AuthDesk.dao.UserDao;
import com.example.AuthDesk.dto.LoginDto;
import com.example.AuthDesk.dto.ResponseDto;
import com.example.AuthDesk.dto.RegisterDto;
import com.example.AuthDesk.entity.Role;
import com.example.AuthDesk.entity.User;
import com.example.AuthDesk.exception.DataExistsException;
import com.example.AuthDesk.exception.DataNotFoundException;
import com.example.AuthDesk.security.JwtUtil;
import com.example.AuthDesk.service.AuthService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {
	
	UserDao userDao;
	PasswordEncoder encoder;
	AuthenticationManager authenticationManager;
	UserDetailsService userDetailsService;
	JwtUtil jwtUtil;

	@Override
	public ResponseDto register(@Valid RegisterDto userDto) {
		
		 if (!"Admin".equalsIgnoreCase(userDto.getRole())) {
		        throw new DataExistsException("Only Admin can be registered via this endpoint");
		    }
		 
		if (userDao.isAdminExist()) {
			throw new DataExistsException("Admin already exists");
		}

	    // Validate username and email
	    if (!userDao.isUsernameUnique(userDto.getUsername())) {
	        throw new DataExistsException("Username already exists: " + userDto.getUsername());
	    }
	    if (!userDao.isEmailUnique(userDto.getEmail())) {
	        throw new DataExistsException("Email already exists: " + userDto.getEmail());
	    }

	    // Create admin
	    User admin = new User(
	            null,
	            userDto.getUsername(),
	            userDto.getFirstName(),
	            userDto.getLastName(),
	            userDto.getEmail(),
	            encoder.encode(userDto.getPassword()),
	            Role.ROLE_ADMIN,
	            false
	    );

	    User savedAdmin = userDao.saveUser(admin);

	    return new ResponseDto("Admin registered successfully", savedAdmin.getId());
	}

	@Override
	public ResponseDto login(@Valid LoginDto loginDto) {
	    try {
	        System.out.println("🔹 Trying login for email: " + loginDto.getEmail());
	        authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
	        );
	        System.out.println("✅ AuthenticationManager succeeded");

	        UserDetails userDetails = userDetailsService.loadUserByUsername(loginDto.getEmail());
	        System.out.println("✅ Loaded user details: " + userDetails.getUsername());

	        String token = jwtUtil.generateToken(userDetails);
	        User user = userDao.findByEmail(loginDto.getEmail());

	        Map<String, Object> response = new HashMap<>();
	        response.put("token", token);
	        response.put("name", user.getFirstName() + " " + user.getLastName());
	        response.put("email", user.getEmail());
	        response.put("role", user.getRole().name());

	        return new ResponseDto("Login success", response);


	    } catch (Exception e) {
	        e.printStackTrace(); // 👈 VERY IMPORTANT
	        throw new DataNotFoundException("Invalid email or password");
	    }
	}


	}

