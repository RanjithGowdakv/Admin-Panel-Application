package com.example.AuthDesk.service.impl;

import java.util.Collections;
import java.util.List;

import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.AuthDesk.dao.UserDao;
import com.example.AuthDesk.dto.ResponseDto;
import com.example.AuthDesk.dto.SearchUserDto;
import com.example.AuthDesk.dto.UserDto;
import com.example.AuthDesk.dto.RegisterDto;
import com.example.AuthDesk.entity.Role;
import com.example.AuthDesk.entity.User;
import com.example.AuthDesk.exception.DataExistsException;
import com.example.AuthDesk.exception.DataNotFoundException;
import com.example.AuthDesk.exception.UnauthorizedAccessException;
import com.example.AuthDesk.security.CustomUser;
import com.example.AuthDesk.service.AdminService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class AdminServiceImpl implements AdminService {
	
	UserDao userDao;
	PasswordEncoder encoder;
	
	@Override
	public ResponseDto addUser(@Valid UserDto userDto ,CustomUser currentUser ) {
		Authentication authentication =SecurityContextHolder.getContext().getAuthentication();
		String CurrentUser = authentication.getName();
		User user = userDao.findByEmail(CurrentUser);
		
		if (user.getRole() != Role.ROLE_ADMIN) {
		    throw new UnauthorizedAccessException("Only Admin can add users");
		}

		if (userDao.existsByUsername(userDto.getUsername())) {
		    throw new DataExistsException("Username already exists: " + userDto.getUsername());
		}

		if (userDao.existsByEmail(userDto.getEmail())) {
		    throw new DataExistsException("Email already exists: " + userDto.getEmail());
		}
		
		if(currentUser == null || currentUser.getRole()!=Role.ROLE_ADMIN) {
			throw new  AuthorizationDeniedException("Login as Admin to Add user. ");
		}
		
		User newUser = new User();
        newUser.setUsername(userDto.getUsername());
        newUser.setFirstName(userDto.getFirstName());
        newUser.setLastName(userDto.getLastName());
        newUser.setEmail(userDto.getEmail());
        newUser.setPassword(encoder.encode(userDto.getPassword()));
        newUser.setRole(Role.ROLE_USER);
        newUser.setStatus(true);
   
        User savedUser = userDao.saveUser(newUser);
        return new ResponseDto("User Added Successfully", savedUser.getId());
	}

	@Override
	public ResponseDto searchUsers(@Valid SearchUserDto searchuserDto) {
        List<User> users = userDao.searchUsers(searchuserDto);
        if (users.isEmpty()) {
            return new ResponseDto("No users found", users); // empty list with message
        }
		
	    return new ResponseDto("users search completed successfully", users);
	}

	
	
	
	
}
	
	
	
	
	
	
	


