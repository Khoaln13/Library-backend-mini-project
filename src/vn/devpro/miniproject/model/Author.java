package vn.devpro.miniproject.model;

public class Author {

	private int id;
	private String code;
	private String firstname;
	private String lastname;
	
	public void display() {
		System.out.printf("%-10s %-25s\n", this.code, this.firstname + " " + this.lastname);
	}
	
	public Author() {
		super();
	}
	public Author(int id, String code, String firstname, String lastname) {
		super();
		this.id = id;
		this.code = code;
		this.firstname = firstname;
		this.lastname = lastname;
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
	
	
}
