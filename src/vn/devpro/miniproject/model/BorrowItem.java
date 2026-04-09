package vn.devpro.miniproject.model;

import vn.devpro.miniproject.service.AuthorService;
import vn.devpro.miniproject.service.BookService;
import vn.devpro.miniproject.service.BorrowRecordService;
import vn.devpro.miniproject.service.CategoryService;

public class BorrowItem {

	private int id;
	private int bookId;
	private int quantity;
	private int borrowRecordId;
	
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
		
		BorrowRecord borrowRecord = BorrowRecordService.findById(this.borrowRecordId);
		
		System.out.printf("%-40s %-25s %-25s %8d %-12s\n", book.getName(), authorName,
				categoryName, this.quantity, borrowRecord.getReturnDate());
	}
	
	
	public BorrowItem() {
		super();
	}
	public BorrowItem(int id, int bookId, int quantity, int borrowRecordId) {
		super();
		this.id = id;
		this.bookId = bookId;
		this.quantity = quantity;
		this.borrowRecordId = borrowRecordId;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
	public int getBorrowRecordId() {
		return borrowRecordId;
	}
	public void setBorrowRecordId(int borrowRecordId) {
		this.borrowRecordId = borrowRecordId;
	}
	
}
