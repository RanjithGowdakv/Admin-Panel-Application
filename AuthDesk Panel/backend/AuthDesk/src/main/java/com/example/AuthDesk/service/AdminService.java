package com.example.AuthDesk.service;

import com.example.AuthDesk.dto.ResponseDto;
import com.example.AuthDesk.dto.SearchUserDto;
import com.example.AuthDesk.dto.UserDto;
import com.example.AuthDesk.entity.User;
import com.example.AuthDesk.security.CustomUser;

import jakarta.validation.Valid;

public interface AdminService {

	ResponseDto addUser(@Valid UserDto userDto, CustomUser currentUser);

	ResponseDto searchUsers(@Valid SearchUserDto searchuserDto);





	

	




	


}
