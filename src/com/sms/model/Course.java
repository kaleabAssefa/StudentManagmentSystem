package com.sms.model;

public class Course {
private int cid;
private String courseName;
private String durantion;
private double fee;







public Course() {
	super();
	// TODO Auto-generated constructor stub
}
public Course(int cid, String courseName, String durantion, double fee) {
	super();
	this.cid = cid;
	this.courseName = courseName;
	this.durantion = durantion;
	this.fee = fee;
}
public int getCid() {
	return cid;
}
public void setCid(int cid) {
	this.cid = cid;
}
public String getCourseName() {
	return courseName;
}
public void setCourseName(String courseName) {
	this.courseName = courseName;
}
public String getDurantion() {
	return durantion;
}
public void setDurantion(String durantion) {
	this.durantion = durantion;
}
public double getFee() {
	return fee;
}
public void setFee(double fee) {
	this.fee = fee;
}




}
