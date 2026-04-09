package vn.devpro.miniproject.service;

import java.util.ArrayList;
import java.util.List;

import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.model.BorrowItem;
import vn.devpro.miniproject.model.BorrowRecord;
import vn.devpro.miniproject.model.Reader;

public class BorrowRecordService {

	public static BorrowRecord findById(int id) {
		List<BorrowRecord> borrowRecords = LibraryDb.getBorrowRecords();
		for(BorrowRecord borrowRecord : borrowRecords) {
			if(borrowRecord.getId() == id) {
				return borrowRecord;
			}
		}
		return null;
	}
	
	public static BorrowRecord findByCode(String code) {
		List<BorrowRecord> borrowRecords = LibraryDb.getBorrowRecords();
		for(BorrowRecord borrowRecord : borrowRecords) {
			if(borrowRecord.getCode().equals(code.trim())) {
				return borrowRecord;
			}
		}
		return null;
	}

	public static List<BorrowRecord> findByReaderId(int readerId) {
		List<BorrowRecord> borrowRecords = LibraryDb.getBorrowRecords();
		List<BorrowRecord> result = new ArrayList<BorrowRecord>();
		for(BorrowRecord borrowRecord : borrowRecords) {
			if(borrowRecord.getReaderId() == readerId) {
				result.add(borrowRecord);
			}
		}
		return result;
	}
	
	public static void insert(BorrowRecord borrowRecord) {
		LibraryDb.getBorrowRecords().add(borrowRecord);
	}
	public static void displayAll() {
		List<BorrowRecord> borrowRecords = LibraryDb.getBorrowRecords();
		System.out.println("\t\t\tDANH SACH PHIEU MUON SACH");
		System.out.printf("%-12s %-25s\n", "Ma phieu muon", "Ten doc gia");
		for( BorrowRecord borrowRecord : borrowRecords) {
			Reader reader = ReaderService.findById(borrowRecord.getReaderId());
			String readerName = reader == null ? "" : (reader.getFirstname() + " " + reader.getLastname());
			System.out.printf("%-12s %-25s\n", borrowRecord.getCode(), readerName);
		}
	}
	public static void display(BorrowRecord borrowRecord, List<BorrowItem> borrowItems) {
		
		borrowRecord.display();
		BorrowItemService.displayList(borrowItems);
		
	}

	public static void delete(BorrowRecord borrowRecord, List<BorrowItem> borrowItems) {
		List<BorrowRecord> borrowRecords = LibraryDb.getBorrowRecords();
		int index = -1;
		for(int i = 0; i < borrowRecords.size(); i++) {
			if(borrowRecords.get(i).getId() == borrowRecord.getId()) {
				index = i;
			}
		}
		
		if(index == -1) {
			System.out.println("Loi co so du lieu!");
			return;
		}
		for(BorrowItem borrowItem : borrowItems) {
			BorrowItemService.delete(borrowItem);
		}
		
		LibraryDb.getBorrowRecords().remove(index);
	}
}
