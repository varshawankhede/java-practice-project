package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Login;
import com.repository.LoginRepository;

@Service
public class LoginService {
	//autowired repository
	@Autowired
	private LoginRepository loginRepository;
	
	public void saveLoginDetails(Login login) {
		this.loginRepository.saveLoginaCredentials(login);
	}
	
	public List<Login> getLogincredentials() {
		List<Login> listOfLogin = this.loginRepository.getAlloginCredentials();
		return listOfLogin;
	}
}
