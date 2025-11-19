package com.example.AuthDesk.service;

import com.example.AuthDesk.dto.LoginDto;
import com.example.AuthDesk.dto.ResponseDto;
import com.example.AuthDesk.dto.RegisterDto;

import jakarta.validation.Valid;

public interface AuthService {

	ResponseDto register(@Valid RegisterDto userDto);

	ResponseDto login(@Valid LoginDto loginDto);

}
