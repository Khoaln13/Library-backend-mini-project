package vn.devpro.miniproject.model;

import vn.devpro.miniproject.service.AuthorService;
import vn.devpro.miniproject.service.CategoryService;

public class Book {

	private int id;
	private String code;
	private String name;
	private int authorId;
	private int categoryId;
	private int numberOfPages;
	private int quantity;
	
	public void display() {
		Category category = CategoryService.findById(categoryId);
		Author author = AuthorService.findById(authorId);
		
		String authorName = author == null ? "" : (author.getFirstname() + " " + author.getLastname());
		String categoryName = category == null ? "" : category.getName();
		System.out.printf("%-10s %-40s %-25s %-20s %8d %8d\n", this.code, this.name, 
				authorName, categoryName, this.numberOfPages, this.quantity);
	}
	
	public Book() {
		super();
	}
	public Book(int id, String code, String name, int authorId, int categoryId, int numberOfPages, int quantity) {
		super();
		this.id = id;
		this.code = code;
		this.name = name;
		this.authorId = authorId;
		this.categoryId = categoryId;
		this.numberOfPages = numberOfPages;
		this.quantity = quantity;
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
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAuthorId() {
		return authorId;
	}
	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public int getNumberOfPages() {
		return numberOfPages;
	}
	public void setNumberOfPages(int numberOfPages) {
		this.numberOfPages = numberOfPages;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
}
