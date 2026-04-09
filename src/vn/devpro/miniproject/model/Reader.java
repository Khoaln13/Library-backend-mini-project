package vn.devpro.miniproject.model;

import java.time.LocalDate;

public class Reader {

	private int id;
	private String code;
	private String firstname;
	private String lastname;
	private String gender;
	private LocalDate dateOfBirth;
	private boolean isStudent;
	
	public void display() {
		System.out.printf("%-10s %-25s %-10s %-9s %-5s\n", this.code, 
				this.firstname + " " + this.lastname, this.dateOfBirth.toString(), this.gender, isStudent?"Co":"Khong");
	}
	public Reader() {
		super();
	}
	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getCode() {
		return code;
	}


	public void setCode(String code) {
		this.code = code;
	}


	public String getFirstname() {
		return firstname;
	}


	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}


	public String getLastname() {
		return lastname;
	}


	public void setLastname(String lastname) {
		this.lastname = lastname;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}


	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}


	public boolean isStudent() {
		return isStudent;
	}


	public void setStudent(boolean isStudent) {
		this.isStudent = isStudent;
	}


	public Reader(int id, String code, String firstname, String lastname, String gender, LocalDate dateOfBirth,
			boolean isStudent) {
		super();
		this.id = id;
		this.code = code;
		this.firstname = firstname;
		this.lastname = lastname;
		this.gender = gender;
		this.dateOfBirth = dateOfBirth;
		this.isStudent = isStudent;
	}


	
	
	
}
