/**
 * 
 */
package com.cj.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "username", nullable = true, unique = true)
	private String username;

	@Column(name = "password", nullable = true)
	private String password;

	@Column(name = "email", nullable = false, unique = true)
	private String email;

	@Column(name = "email_verified", nullable = false)
	private boolean emailVerified = false;

	@Column(name = "phone_number", length = 15, unique = true)
	private String phoneNumber;

	@Column(name = "phone_number_verified", nullable = false)
	private boolean phoneNumberVerified = false;

	private String name;

	

}
