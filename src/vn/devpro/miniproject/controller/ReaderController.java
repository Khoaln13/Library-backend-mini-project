package vn.devpro.miniproject.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.model.Reader;
import vn.devpro.miniproject.service.ReaderService;

public class ReaderController {

	static Scanner sc = new Scanner(System.in);

	public static void execute() {
		do {
			System.out.println("\t\tCAP NHAT THONG TIN DOC GIA");
			System.out.println("Chon mot chuc nang cap nhat");
			System.out.println("\t1. Hien thi danh sach");
			System.out.println("\t2. Them moi");
			System.out.println("\t3. Sua thong tin");
			System.out.println("\t4. Xoa thong tin");
			System.out.println("\t5. Sap xep dan sach theo ten");
			System.out.println("\t0. Quay lai");

			System.out.println("Lua chon cua ban: ");
			int choose = Integer.parseInt(sc.nextLine());
			switch (choose) {
			case 1:
				display();
				break;
			case 2:
				add();
				break;
			case 3:
				edit();
				break;
			case 4:
				delete();
				break;
			case 5:
				sortByName();
				break;
			case 0:
				return;
			default:
				System.out.println("Lua chon khong hop le, xin chon lai!");
			}
		} while (true);
	}

	private static void display() {
		System.out.println("\t\t\tDANH SACH DOC GIA");
		System.out.printf("%-10s %-25s %-10s %-9s %-5s\n", "Ma doc gia", "Ten doc gia", "Ngay sinh", "Gioi tinh",
				"La SV");
		ReaderService.displayAll();
	}

	private static void add() {
		System.out.println("\t\t\tNHAP THONG TIN");
		
		System.out.println("Nhap ten cua doc gia");
		System.out.print("Ho va dem: ");
		String firstname = sc.nextLine();
		System.out.print("Ten: ");
		String lastname = sc.nextLine();
		
		LocalDate dateOfBirth = null;
		try {
		System.out.print("Nhap ngay sinh(yyyy-MM-dd): ");
		String day = sc.nextLine();
		dateOfBirth = LocalDate.parse(day);
		} catch(Exception e) {
			System.out.println("Hay nhap dung dinh dang yyyy-MM-dd (VD: 2026-03-24)");
			return;
		}
		
		System.out.print("Nhap gioi tinh: ");
		String gender = sc.nextLine();
		System.out.print("Doc gia la sinh vien? ( 1-Yes, 0-No)");
		int n = Integer.parseInt(sc.nextLine());
		boolean isStudent = n == 1 ? true : false;
		
		if(ReaderService.isExist(firstname, lastname, gender, dateOfBirth, isStudent)) {
			System.out.println("Doc gia da ton tai!");
			return;
		}
		
		Reader reader = new Reader(LibraryDb.getReaderId(), 
				"R" + String.format("%06d", LibraryDb.getReaderId()), 
				firstname, lastname, gender, dateOfBirth, isStudent);
		ReaderService.insert(reader);
		LibraryDb.setReaderId(LibraryDb.getReaderId() + 1);
	}

	private static void edit() {
		System.out.println("\t\t\tSUA THONG TIN");
		System.out.print("Nhap ma doc gia: ");
		String code = sc.nextLine();
		int index = ReaderService.getIndexByCode(code);
		if( index == -1) {
			System.out.println("Khong tim thay doc gia");
			return;
		}
		
		Reader reader = ReaderService.findByIndex(index);
		Reader newReader = new Reader(reader.getId(),reader.getCode(),reader.getFirstname(),
				reader.getLastname(),reader.getGender(), reader.getDateOfBirth(), reader.isStudent());

		int choose;
		
		System.out.print("Ban muon sua ten doc gia? (1-yes, 0-no):");
		choose = Integer.parseInt(sc.nextLine());
		if(choose == 1) {
			System.out.println("Nhap ten cua doc gia");
			System.out.print("Ho va dem: ");
			String firstname = sc.nextLine();
			System.out.print("Ten: ");
			String lastname = sc.nextLine();
			
			newReader.setFirstname(firstname);
			newReader.setLastname(lastname);
		}
		
		System.out.print("Ban muon sua ngay sinh cua doc gia? (1-yes, 0-no):");
		choose = Integer.parseInt(sc.nextLine());
		if(choose == 1) {
			
			try {
			System.out.print("Nhap ngay sinh(yyyy-MM-dd): ");
			String day = sc.nextLine();
			LocalDate dateOfBirth = LocalDate.parse(day);
			
			newReader.setDateOfBirth(dateOfBirth);
			} catch(Exception e) {
				System.out.println("Hay nhap dung dinh dang yyyy-MM-dd (VD: 2026-03-24)");
				return;
			}
		}
		
		System.out.print("Ban muon sua gioi tinh doc gia? (1-yes, 0-no):");
		choose = Integer.parseInt(sc.nextLine());
		if(choose == 1) {
			System.out.print("Nhap gioi tinh: ");
			String gender = sc.nextLine();
			
			newReader.setGender(gender);
		}
		
		System.out.print("Ban muon sua doc gia la sinh vien hay khong? (1-yes, 0-no):");
		choose = Integer.parseInt(sc.nextLine());
		
		if(choose == 1) {
			System.out.print("Doc gia la sinh vien? ( 1-Yes, 0-No)");
			int n = Integer.parseInt(sc.nextLine());
			boolean isStudent = n == 1 ? true : false;
			newReader.setStudent(isStudent);
		}
		
		ReaderService.update(index,newReader);
	}

	private static void delete() {
		System.out.println("\t\t\tXOA THONG TIN");
		System.out.print("Nhap ma doc gia: ");
		String code = sc.nextLine();
		int index = ReaderService.getIndexByCode(code);
		if( index == -1) {
			System.out.println("Khong tim thay doc gia");
			return;
		}
		
		ReaderService.deleteByIndex(index);
	}
	
	private static void sortByName() {
		System.out.println("\t\t\tDANH SACH DOC GIA SAP XEP THEO TEN");
		System.out.printf("%-10s %-25s %-10s %-9s %-5s\n", "Ma doc gia", "Ten doc gia", "Ngay sinh", "Gioi tinh",
				"La SV");
		List<Reader> sortByNameReaders = ReaderService.sortByName();
		ReaderService.displayList(sortByNameReaders);
	}
}
