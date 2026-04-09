package vn.devpro.miniproject.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.model.Author;
import vn.devpro.miniproject.model.Book;
import vn.devpro.miniproject.model.Category;

public class BookService {

	public static List<Book> getAll(){
		return LibraryDb.getBooks();
	}
	
	public static void displayAll() {
		List<Book> books = BookService.getAll();
		for(Book book : books) {
			book.display();
		}
	}
	
	public static void displayList(List<Book> books) {
		
		for(Book book : books) {
			book.display();
		}
	}
	
	public static boolean isExist(String name) {
		List<Book> books = BookService.getAll();
		for(Book book : books) {
			if(book.getName().trim().equalsIgnoreCase(name.trim())) {
				return true;
			}
		}
		return false;
	}

	public static void insert(Book book) {
		LibraryDb.getBooks().add(book);
		System.out.println("Them thanh cong!");
	}

	public static int getIndexByCode(String code) {
		List<Book> books = BookService.getAll();
		for(int index = 0; index < books.size() ; index++) {
			if(books.get(index).getCode().trim().equals(code.trim())) {
				return index;
			}
		}
		return -1;
	}
	
	public static Book findByIndex(int index) {
		return LibraryDb.getBooks().get(index);
	}

	public static void update(int index, Book newBook) {
		
		if(BookService.isExist(newBook.getName())) {
			System.out.println("Khong the cap nhat vi trung thong tin!");
			return;
		}
		if(BookService.findByIndex(index) == null) {
			System.out.println("Loi co so du lieu!");
			return;
		}
		
		LibraryDb.getBooks().set(index, newBook);
		System.out.println("Cap nhat thanh cong!");
		
	}

	public static void deleteByIndex(int index) {
		if(BookService.findByIndex(index) == null) {
			System.out.println("Loi co so du lieu!");
			return;
		}
		
		LibraryDb.getBooks().remove(index);
		System.out.println("Xoa thanh cong!");
		
	}
	
	public static List<Book> sortByName(){
		List<Book> books = new ArrayList<Book>(LibraryDb.getBooks());
		Collections.sort(books, (o1, o2) -> {
			return o1.getName().compareToIgnoreCase(o2.getName());
		});
		return books;
	}
	
	public static List<Book> groupByCategory(int categoryId){
		List<Book> books = BookService.getAll();
		List<Book> result = new ArrayList<Book>();
		for(Book book : books) {
			if(book.getCategoryId() == categoryId) {
				result.add(book);
			}
		}
		return result;
	}
	
	public static List<Book> groupByAuthor(int authorId){
		List<Book> books = BookService.getAll();
		List<Book> result = new ArrayList<Book>();
		for(Book book : books) {
			if(book.getAuthorId() == authorId) {
				result.add(book);
			}
		}
		return result;
	}
	
	public static List<Book> searchByCategory(int categoryId){
		List<Book> books = BookService.getAll();
		List<Book> result = new ArrayList<Book>();
		for(Book book : books) {
			if(book.getCategoryId() == categoryId) {
				result.add(book);
			}
		}
		return result;
	}
	
	public static List<Book> searchByAuthor(int authorId){
		List<Book> books = BookService.getAll();
		List<Book> result = new ArrayList<Book>();
		for(Book book : books) {
			if(book.getAuthorId() == authorId) {
				result.add(book);
			}
		}
		return result;
	}

	public static List<Book> searchByNameWithKeyWord(String keyword) {
		List<Book> books = BookService.getAll();
		List<Book> result = new ArrayList<Book>();
		for(Book book : books) {
			if(book.getName().toLowerCase().contains(keyword.toLowerCase()) ) {
				result.add(book);
			}
		}
		return result;
		
	}
	
	

	public static Book getById(int id) {
		List<Book> books = BookService.getAll();
		for(Book book : books) {
			if(book.getId() == id) {
				return book;
			}
		}
		
		return null;
	}
}
