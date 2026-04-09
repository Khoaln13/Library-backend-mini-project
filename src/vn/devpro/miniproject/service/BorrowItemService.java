package vn.devpro.miniproject.service;

import java.util.ArrayList;
import java.util.List;

import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.model.Book;
import vn.devpro.miniproject.model.BorrowItem;

public class BorrowItemService {
	
	public static void displayList(List<BorrowItem> borrowItems) {
		for(BorrowItem borrowItem : borrowItems) {
			borrowItem.display();
		}
	}

	public static List<BorrowItem> searchByBorrowRecordId(int borrowrecordId){
		List<BorrowItem> borrowItems = LibraryDb.getBorrowItems();
		List<BorrowItem> result = new ArrayList<BorrowItem>();
		
		for(BorrowItem borrowItem : borrowItems) {
			if(borrowItem.getBorrowRecordId() == borrowrecordId) {
				result.add(borrowItem);
			}
		}
		return result;
	}
	public static void insert(BorrowItem borrowItem) {
		LibraryDb.getBorrowItems().add(borrowItem);
		List<Book> books = BookService.getAll();
		for(int i = 0; i < books.size(); i++) {
			if(books.get(i).getId() == borrowItem.getBookId()) {
				LibraryDb.getBooks().get(i).setQuantity(
						LibraryDb.getBooks().get(i).getQuantity() - borrowItem.getQuantity());
			}
		}
	}

	public static void delete(BorrowItem borrowItem) {
		List<BorrowItem> borrowItems = LibraryDb.getBorrowItems();
		int index = -1;
		for(int i = 0; i < borrowItems.size(); i++ ) {
			if(borrowItems.get(i).getId() == borrowItem.getId()) {
				index = i;
			}
		}
		
		if(index == -1) {
			System.out.println("Loi co so du lieu, khong ton tai item!");
			return;
		}
		
		LibraryDb.getBorrowItems().remove(index);
		
		List<Book> books = LibraryDb.getBooks();
		int bookIndex = -1;
		for(int i = 0; i < books.size(); i++ ) {
			if(books.get(i).getId() == borrowItem.getBookId()) {
				bookIndex = i;
			}
		}
		
		if(bookIndex == -1) {
			System.out.println("Loi co so du lieu, khong ton tai book!");
			return;
		}
		LibraryDb.getBooks().get(bookIndex).setQuantity(
				LibraryDb.getBooks().get(bookIndex).getQuantity() + borrowItem.getQuantity());
	}
}
