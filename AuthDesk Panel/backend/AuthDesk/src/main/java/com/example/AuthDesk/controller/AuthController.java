package com.example.AuthDesk.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.AuthDesk.dto.LoginDto;
import com.example.AuthDesk.dto.ResponseDto;
import com.example.AuthDesk.dto.RegisterDto;
import com.example.AuthDesk.service.AuthService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {
	
	AuthService authService;
	
	    @PostMapping("/register")
	    @ResponseStatus(HttpStatus.CREATED)
	    public ResponseDto register(@Valid @RequestBody RegisterDto userDto) {
	        return authService.register(userDto);
	    }
	 
	    @PostMapping("/login")
	    @ResponseStatus(value = HttpStatus.OK)
		public ResponseDto login(@Valid @RequestBody LoginDto loginDto) {
			return authService.login(loginDto);
		}
	    

}
