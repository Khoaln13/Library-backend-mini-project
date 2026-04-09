package vn.devpro.miniproject.dto;

import vn.devpro.miniproject.model.Author;
import vn.devpro.miniproject.model.Book;
import vn.devpro.miniproject.model.Category;
import vn.devpro.miniproject.service.AuthorService;
import vn.devpro.miniproject.service.BookService;
import vn.devpro.miniproject.service.CategoryService;

public class CartItem {

	private int bookId;
	private int quantity;
	
	public void display() {
		 
		Book book = BookService.getById(this.bookId);
		String categoryName, authorName;
		if(book == null) {
			categoryName = "";
			authorName = "";
		}
		else {
			Category category = CategoryService.findById(book.getCategoryId());
			categoryName = category == null ? "" : category.getName();
			Author author = AuthorService.findById(book.getAuthorId());
			authorName = author == null ? "" : (author.getFirstname() + " " + author.getLastname());
			
		}
		
		System.out.printf("%-40s %-25s %-25s\n", book.getName(), authorName,
				categoryName);
	}
	
	
	public CartItem() {
		super();
	}
	public CartItem(int bookId, int quantity) {
		super();
		this.bookId = bookId;
		this.quantity = quantity;
	}
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	
}
