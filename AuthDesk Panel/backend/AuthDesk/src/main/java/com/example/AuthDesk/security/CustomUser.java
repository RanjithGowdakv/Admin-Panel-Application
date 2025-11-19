package com.example.AuthDesk.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.AuthDesk.entity.Role;
import com.example.AuthDesk.entity.User;

public class CustomUser implements UserDetails {
	
	User user;
	

	public CustomUser(User user) {
		this.user = user;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return List.of(new SimpleGrantedAuthority(user.getRole().name()));
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return user.getPassword();
	}

	
	@Override
    public String getUsername() {
        return user.getEmail(); 
    }


	public Role getRole() {
		// TODO Auto-generated method stub
		return user.getRole();
	}

}
