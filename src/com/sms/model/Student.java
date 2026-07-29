package com.sms.model;

public class Student {
private int sno;
private String sname;
private String email;
private String mobileNumber;
private String gender;
private String city;


public Student(int sno, String sname, String email, String mobileNumber, String gender, String city) {
	super();
	this.sno = sno;
	this.sname = sname;
	this.email = email;
	this.mobileNumber = mobileNumber;
	this.gender = gender;
	this.city = city;
}
public Student() {
	// TODO Auto-generated constructor stub
}
public int getSno() {
	return sno;
}
public void setSno(int sno) {
	this.sno = sno;
}
public String getSname() {
	return sname;
}
public void setSname(String sname) {
	this.sname = sname;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getMobileNumber() {
	return mobileNumber;
}
public void setMobileNumber(String mobileNumber) {
	this.mobileNumber = mobileNumber;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	
	this.city = city;
}



}
