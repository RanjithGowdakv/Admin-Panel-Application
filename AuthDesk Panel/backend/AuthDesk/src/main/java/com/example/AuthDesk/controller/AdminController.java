package com.example.AuthDesk.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.AuthDesk.dto.ResponseDto;
import com.example.AuthDesk.dto.SearchUserDto;
import com.example.AuthDesk.dto.UserDto;
import com.example.AuthDesk.security.CustomUser;
import com.example.AuthDesk.service.AdminService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/auth/admin")
public class AdminController {
	
	AdminService adminService;
	
	    @PostMapping("/adduser")
	    @ResponseStatus(HttpStatus.CREATED)
	    public ResponseDto addUser(@Valid @RequestBody UserDto userDto , @AuthenticationPrincipal CustomUser currentUser) {
	        return adminService.addUser(userDto ,currentUser);
	    }
	    
	    @PostMapping("/searchuser")
		@ResponseStatus(HttpStatus.OK)
		public ResponseDto searchUser(@Valid @RequestBody SearchUserDto searchuserDto) {
		    return adminService.searchUsers(searchuserDto);
		}
	    
	   

}
