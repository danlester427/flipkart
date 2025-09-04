package com.example.flipcart.dto;

public class studentDto {
	int age;
	String name;
	String subject;
	public studentDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public studentDto(int age, String name, String subject) {
		super();
		this.age = age;
		this.name = name;
		this.subject = subject;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	@Override
	public String toString() {
		return "studentDto [age=" + age + ", name=" + name + ", subject=" + subject + "]";
	}
	
}
