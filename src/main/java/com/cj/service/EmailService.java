/**
 * 
 */
package com.cj.service;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

/**
 * 
 */
@Service
@RequiredArgsConstructor
public class EmailService {

	private final JavaMailSender mailSender = null;

	public void sendFeedbackEmail() {
		
	}

	

}
