package com.example.demo.entities;

public class OtpRequest {
	
	private String otp;
	private String username;
	private String message;
	public OtpRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public OtpRequest(String otp, String username, String message) {
		super();
		this.otp = otp;
		this.username = username;
		this.message = message;
	}
	public String getOtp() {
		return otp;
	}
	public void setOtp(String otp) {
		this.otp = otp;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	@Override
	public String toString() {
		return "OtpRequest [otp=" + otp + ", username=" + username + ", message=" + message + "]";
	}
	

}
