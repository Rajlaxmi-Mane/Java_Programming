package com.studentmanagement;

public class Student {
	private int id;
	private String name;
	private double marks;
	private String email;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "id=" + id + ", name=" + name + ", marks=" + marks + ", email=" + email ;
	}
	public Student(int id, String name, double marks, String email) {
		this.id = id;
		this.name = name;
		this.marks = marks;
		this.email = email;
	}
}
