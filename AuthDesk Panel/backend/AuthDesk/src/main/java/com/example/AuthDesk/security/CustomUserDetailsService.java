package com.example.AuthDesk.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.AuthDesk.entity.User;
import com.example.AuthDesk.exception.DataNotFoundException;
import com.example.AuthDesk.repository.UserRepository;

import lombok.AllArgsConstructor;


@Component
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
	
	UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		 User user = userRepository.findByEmailIgnoreCase(email)
	                .orElseThrow(() -> new DataNotFoundException("User not found with email: " + email));
	        
	        return new CustomUser(user);
	}

}
