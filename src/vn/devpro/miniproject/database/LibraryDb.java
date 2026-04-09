package vn.devpro.miniproject.database;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import vn.devpro.miniproject.model.Author;
import vn.devpro.miniproject.model.Book;
import vn.devpro.miniproject.model.BorrowItem;
import vn.devpro.miniproject.model.BorrowRecord;
import vn.devpro.miniproject.model.Category;
import vn.devpro.miniproject.model.Reader;

public class LibraryDb {

	private static int readerId = 1;
	private static List<Reader> readers = new ArrayList<Reader>();
	
	private static int authorId = 1;
	private static List<Author> authors = new ArrayList<Author>();
	
	private static int bookId = 1;
	private static List<Book> books = new ArrayList<Book>();
	
	private static int categoryId = 1;
	private static List<Category> categories = new ArrayList<Category>();
	
	private static int borrowRecordId = 1;
	private static List<BorrowRecord> borrowRecords = new ArrayList<BorrowRecord>();
	
	private static int borrowItemId = 1;
	private static List<BorrowItem> borrowItems = new ArrayList<BorrowItem>();

	public static void initDb() {
		readers.add(new Reader(readerId, "R" + String.format("%06d", readerId++), "Nguyen Van", "Binh", "Nam", 
				LocalDate.parse("2000-02-02"),
				false));
		readers.add(new Reader(readerId, "R" + String.format("%06d", readerId++), "Tran Thi", "Anh", "Nu",
				LocalDate.parse("2006-04-15"), true));

		readers.add(new Reader(readerId, "R" + String.format("%06d", readerId++), "Le Van", "Hieu", "Nam",
				LocalDate.parse("2001-02-02"), false));

		readers.add(new Reader(readerId, "R" + String.format("%06d", readerId++), "Pham Thi", "Dung", "Nu",
				LocalDate.parse("2005-09-12"), true));

		readers.add(new Reader(readerId, "R" + String.format("%06d", readerId++), "Hoang Van", "Tuan", "Nam",
				LocalDate.parse("1999-03-29"), false));
		
		authors.add(new Author(authorId, "A" + String.format("%06d", authorId++), "Nguyen Van", "Hieu"));
	    authors.add(new Author(authorId, "A" + String.format("%06d", authorId++), "Tran Thi", "Mai"));
	    authors.add(new Author(authorId, "A" + String.format("%06d", authorId++), "Le Hoang", "Nam"));
	    authors.add(new Author(authorId, "A" + String.format("%06d", authorId++), "Pham Quang", "Huy"));
	    authors.add(new Author(authorId, "A" + String.format("%06d", authorId++), "Do Minh", "Tuan"));
	    authors.add(new Author(authorId, "A" + String.format("%06d", authorId++), "Vo Thanh", "Dat"));
	    
	    categories.add(new Category(categoryId, "C" + String.format("%06d", categoryId++), "Programming")); //1
	    categories.add(new Category(categoryId, "C" + String.format("%06d", categoryId++), "Database"));    //2
	    categories.add(new Category(categoryId, "C" + String.format("%06d", categoryId++), "Networking"));  //3
	    categories.add(new Category(categoryId, "C" + String.format("%06d", categoryId++), "AI"));          //4
		
		
	    books.add(new Book(bookId, "B" + String.format("%06d", bookId++),
	            "Lap Trinh Java Co Ban", 1, 1, 300, 12));

	    books.add(new Book(bookId, "B" + String.format("%06d", bookId++),
	            "Lap Trinh Huong Doi Tuong Java", 1, 1, 350, 10));

	    books.add(new Book(bookId, "B" + String.format("%06d", bookId++),
	            "Cau Truc Du Lieu va Giai Thuat", 2, 1, 400, 15));

	    books.add(new Book(bookId, "B" + String.format("%06d", bookId++),
	            "Giai Thuat Nang Cao", 2, 1, 450, 8));

	    books.add(new Book(bookId, "B" + String.format("%06d", bookId++),
	            "Co So Du Lieu", 3, 2, 320, 14));

	    books.add(new Book(bookId, "B" + String.format("%06d", bookId++),
	            "He Quan Tri Co So Du Lieu", 3, 2, 380, 9));

	    books.add(new Book(bookId, "B" + String.format("%06d", bookId++),
	            "Mang May Tinh Co Ban", 4, 3, 360, 11));

	    books.add(new Book(bookId, "B" + String.format("%06d", bookId++),
	            "Mang May Tinh Nang Cao", 4, 3, 500, 0));

	    books.add(new Book(bookId, "B" + String.format("%06d", bookId++),
	            "Tri Tue Nhan Tao Co Ban", 5, 4, 280, 13));

	    books.add(new Book(bookId, "B" + String.format("%06d", bookId++),
	            "Machine Learning Ung Dung", 6, 4, 420, 6));
	    
	   
	}

	public static int getBorrowRecordId() {
		return borrowRecordId;
	}

	public static void setBorrowRecordId(int borrowRecordId) {
		LibraryDb.borrowRecordId = borrowRecordId;
	}

	public static List<BorrowRecord> getBorrowRecords() {
		return borrowRecords;
	}

	public static void setBorrowRecords(List<BorrowRecord> borrowRecords) {
		LibraryDb.borrowRecords = borrowRecords;
	}

	public static int getBorrowItemId() {
		return borrowItemId;
	}

	public static void setBorrowItemId(int borrowItemId) {
		LibraryDb.borrowItemId = borrowItemId;
	}

	public static List<BorrowItem> getBorrowItems() {
		return borrowItems;
	}

	public static void setBorrowItems(List<BorrowItem> borrowItems) {
		LibraryDb.borrowItems = borrowItems;
	}

	public static int getReaderId() {
		return readerId;
	}

	public static int getAuthorId() {
		return authorId;
	}

	public static void setAuthorId(int authorId) {
		LibraryDb.authorId = authorId;
	}

	public static List<Author> getAuthors() {
		return authors;
	}

	public static void setAuthors(List<Author> authors) {
		LibraryDb.authors = authors;
	}

	public static int getBookId() {
		return bookId;
	}

	public static void setBookId(int bookId) {
		LibraryDb.bookId = bookId;
	}

	public static List<Book> getBooks() {
		return books;
	}

	public static void setBooks(List<Book> books) {
		LibraryDb.books = books;
	}

	public static int getCategoryId() {
		return categoryId;
	}

	public static void setCategoryId(int categoryId) {
		LibraryDb.categoryId = categoryId;
	}

	public static List<Category> getCategories() {
		return categories;
	}

	public static void setCategories(List<Category> categories) {
		LibraryDb.categories = categories;
	}

	public static void setReaderId(int readerId) {
		LibraryDb.readerId = readerId;
	}

	public static List<Reader> getReaders() {
		return readers;
	}

	public static void setReaders(List<Reader> readers) {
		LibraryDb.readers = readers;
	}

}
