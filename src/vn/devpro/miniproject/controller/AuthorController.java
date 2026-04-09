package vn.devpro.miniproject.controller;

import java.util.List;
import java.util.Scanner;

import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.model.Author;
import vn.devpro.miniproject.service.AuthorService;

public class AuthorController {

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
		System.out.println("\t\t\tDANH SACH TAC GIA");
		System.out.printf("%-10s %-25s\n", "Ma tac gia", "Ten tac gia");
		AuthorService.displayAll();
	}

	private static void add() {
		System.out.println("\t\t\tNHAP THONG TIN");
		
		System.out.println("Nhap ten cua tac gia");
		System.out.print("Ho va dem: ");
		String firstname = sc.nextLine();
		System.out.print("Ten: ");
		String lastname = sc.nextLine();
		
		if(AuthorService.isExist(firstname, lastname)) {
			System.out.println("Tac gia da ton tai");
			return;
		}
		
		int authorId = LibraryDb.getAuthorId();
		Author author = new Author(authorId, "A" + String.format("%06d", authorId), firstname, lastname);
		AuthorService.insert(author);
		LibraryDb.setAuthorId(authorId + 1);
		
	}

	private static void edit() {
		System.out.println("\t\t\tSUA THONG TIN");
		System.out.print("Nhap ma tac gia: ");
		String code = sc.nextLine();
		
		int index = AuthorService.getIndexByCode(code);
		if(index == -1) {
			System.out.println("Tac gia khong ton tai!");
			return;
		}
		
		Author author = AuthorService.findByIndex(index);
		Author newAuthor = new Author(author.getId(), author.getCode(), author.getFirstname(), author.getLastname());
		
		int choose;
		
		System.out.print("Ban muon sua ten tac gia? (1-yes, 0-no):");
		choose = Integer.parseInt(sc.nextLine());
		if(choose == 1) {
			System.out.println("Nhap ten cua tac gia");
			System.out.print("Ho va dem: ");
			String firstname = sc.nextLine();
			System.out.print("Ten: ");
			String lastname = sc.nextLine();
			
			newAuthor.setFirstname(firstname);
			newAuthor.setLastname(lastname);
		}
		
		AuthorService.update(index, newAuthor);
	}

	private static void delete() {
		System.out.println("\t\t\tXOA THONG TIN");
		System.out.print("Nhap ma tac gia: ");
		String code = sc.nextLine();
		
		int index = AuthorService.getIndexByCode(code);
		if(index == -1) {
			System.out.println("Tac gia khong ton tai!");
			return;
		}
		
		AuthorService.deleteByIndex(index);
	}

	private static void sortByName() {
		System.out.println("\t\t\tDANH SACH TAC GIA SAP XEP THEO TEN");
		System.out.printf("%-10s %-25s\n", "Ma tac gia", "Ten tac gia");
		List<Author> sortByNameAuthors = AuthorService.sortByName();
		AuthorService.displayList(sortByNameAuthors);
		
	}
}
