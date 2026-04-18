package com.cigna.service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "secureemail")
public class AuthenticatedEmail {

	@Id
	@Column(name = "sid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long sid;
	@Column(name = "email", nullable = false, unique = true)
	private String email;
	@Column(name = "password", nullable = false)
	private String password;
	
	
	public AuthenticatedEmail() {
		super();
	}


	public AuthenticatedEmail(String email, String password) {
		super();
		this.email = email;
		this.password = password;
	}


	public AuthenticatedEmail(long sid, String email, String password) {
		super();
		this.sid = sid;
		this.email = email;
		this.password = password;
	}


	public long getSid() {
		return sid;
	}


	public void setSid(long sid) {
		this.sid = sid;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	@Override
	public String toString() {
		return "SecureEmail [sid=" + sid + ", email=" + email + ", password=" + password + "]";
	}
	
	
}
