package vn.devpro.miniproject.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.model.Author;

public class AuthorService {

	public static List<Author> getAll() {
		return LibraryDb.getAuthors();
	}
	public static void displayAll() {
		List<Author> authors = AuthorService.getAll();
		for(Author author : authors) {
			author.display();
		}
	}
	
	public static void displayList(List<Author> authors) {

		for(Author author : authors) {
			author.display();
		}
	}
	
	public static boolean isExist(String firstname, String lastname) {
		List<Author> authors = AuthorService.getAll();
		for(Author author : authors) {
			if(author.getFirstname().trim().equalsIgnoreCase(firstname.trim()) && 
				author.getLastname().trim().equalsIgnoreCase(lastname.trim())) {
				return true;
			}
		}
		
		return false;
	}
	public static int getIndexByCode(String code) {
		List<Author> authors = AuthorService.getAll();
		for(int index = 0; index < authors.size(); index++) {
			if(authors.get(index).getCode().trim().equals(code.trim())) {
				return index;
			}
		}
		
		return -1;
	}
	
	public static Author findByIndex(int index) {
		 
		return LibraryDb.getAuthors().get(index);
	}
	
	
	
	public static Author findById(int id) {
		List<Author> authors = AuthorService.getAll();
		
		for(Author author : authors) {
			if(author.getId() == id) {
				return author;
			}
		}
		return null;
	}
	
	public static Author findByCode(String code) {
		List<Author> authors = AuthorService.getAll();
		
		for(Author author : authors) {
			if(author.getCode().trim().equals(code.trim())) {
				return author;
			}
		}
		return null;
	}
	
	public static void insert(Author author) {
		LibraryDb.getAuthors().add(author);
		System.out.println("Them thanh cong");
	}
	public static void update(int index, Author author) {
		if(AuthorService.isExist(author.getFirstname(), author.getLastname())) {
			System.out.println("Khong the sua vi trung thong tin!");
			return;
		}
		if(AuthorService.findByIndex(index) == null) {
			System.out.println("Loi co so du lieu!");
			return;
		}
		LibraryDb.getAuthors().set(index, author);
		System.out.println("Cap nhat thanh cong!");
	}
	
	public static void deleteByIndex(int index) {
		if(AuthorService.findByIndex(index) == null) {
			System.out.println("Loi co so du lieu!");
			return;
		}
		LibraryDb.getAuthors().remove(index);
		System.out.println("Xoa thanh cong!");
	}
	
	public static List<Author> sortByName() {
		List<Author> authors = new ArrayList<Author>(LibraryDb.getAuthors());
		Collections.sort(authors, new Comparator<Author>() {
			@Override
			public int compare(Author o1, Author o2) {
				
				return o1.getLastname().compareToIgnoreCase(o2.getLastname());
			}
		}); 
		return authors;
	}
	
}
