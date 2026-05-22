package com.example.lucknow_loginpage.model;

public class UserCredentialModal {
   private String id;
   private String username;
   private String password;
   private String nagarnigam;
   
   public String getId() {
	return id;
   }
   public void setId(String id) {
	this.id = id;
   }
   public String getUsername() {
	return username;
   }
   public void setUsername(String username) {
	this.username = username;
   }
   public String getPassword() {
	return password;
   }
   public void setPassword(String password) {
	this.password = password;
   }
   public String getNagarnigam() {
	return nagarnigam;
   }
   public void setNagarnigam(String nagarnigam) {
	this.nagarnigam = nagarnigam;
   }
   @Override
   public String toString() {
	return "UserCredentialModal [id=" + id + ", username=" + username + ", password=" + password + ", nagarnigam="
			+ nagarnigam + "]";
   }
   
}
