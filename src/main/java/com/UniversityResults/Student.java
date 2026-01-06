package com.UniversityResults;

public class Student {
	private int id;
	private String name;
	private int marks1;
	private int marks2;
	private int marks3;
	private String email;
	private String phone;
	private String password;

	// No-arg constructor (needed for JSP/Beans)
	public Student() {
	}
	
	// Full constructor
	public Student(int id, String name, int marks1, int marks2, int marks3, String email, String phone,
			String password) {
		super();
		this.id = id;
		this.name = name;
		this.marks1 = marks1;
		this.marks2 = marks2;
		this.marks3 = marks3;
		this.email = email;
		this.phone = phone;
		this.password = password;
	}

	// Getters and Setters (JavaBean rule)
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

	public int getMarks1() {
		return marks1;
	}

	public void setMarks1(int marks1) {
		this.marks1 = marks1;
	}

	public int getMarks2() {
		return marks2;
	}

	public void setMarks2(int marks2) {
		this.marks2 = marks2;
	}

	public int getMarks3() {
		return marks3;
	}

	public void setMarks3(int marks3) {
		this.marks3 = marks3;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}