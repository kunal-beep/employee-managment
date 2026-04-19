package com.klef.fsad.sdp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name="email_details")
public class Email {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
@Column(nullable=false)
private String recipent;
@Column(nullable=false)
private String subject;
@Column(nullable=false,length=1000)
private String messsage;
@Column(nullable=false)
private LocalDateTime sentAt;
@Column(nullable=false)
private String status;




public String getRecipent() {
	return recipent;
}
public void setRecipent(String recipent) {
	this.recipent = recipent;
}
public String getSubject() {
	return subject;
}
public void setSubject(String subject) {
	this.subject = subject;
}
public String getMesssage() {
	return messsage;
}
public void setMesssage(String messsage) {
	this.messsage = messsage;
}
public LocalDateTime getSentAt() {
	return sentAt;
}
public void setSentAt(LocalDateTime sentAt) {
	this.sentAt = sentAt;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
@Override
public String toString() {
	return "Email [recipent=" + recipent + ", subject=" + subject + ", messsage=" + messsage + ", sentAt=" + sentAt
			+ ", status=" + status + "]";
}








}
