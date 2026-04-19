package com.klef.fsad.sdp.model;

public class ForgotPassword {

	
	private String Email;
	private String newPassword;
	
	
	
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public String getNewPassword() {
		return newPassword;
	}
	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}
	
	
	@Override
	public String toString() {
		return "ForgotPassword [Email=" + Email + ", newPassword=" + newPassword + "]";
	}
	
	
}
