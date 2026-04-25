/**
 * 
 */
package com.cj.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class LoginController {

	@Autowired
	private AuthenticationManager authenticationManager;

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Map<String, String> loginData) {
		String email = loginData.get("email");
		String password = loginData.get("password");

		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));

			Map<String, String> response = new HashMap<>();
			response.put("message", "Login successful");
			return ResponseEntity.ok(response);

		} catch (AuthenticationException e) {
			Map<String, String> response = new HashMap<>();
			response.put("message", "Invalid email or password");
			return ResponseEntity.status(401).body(response);
		}
	}
}