package vn.devpro.miniproject.controller;

import java.util.List;
import java.util.Scanner;

import vn.devpro.miniproject.model.BorrowItem;
import vn.devpro.miniproject.model.BorrowRecord;
import vn.devpro.miniproject.service.BorrowItemService;
import vn.devpro.miniproject.service.BorrowRecordService;

public class BorrowRecordController {

	static Scanner sc = new Scanner(System.in);
	public static void execute() {
		do {
			System.out.println("\t\tQUAN LY PHIEU MUON SACH");
			System.out.println("Chon mot chuc nang cap nhat");
			System.out.println("\t1. Xem tat ca phieu muon sach");
			System.out.println("\t2. Hien thi phieu muon");
			System.out.println("\t3. Xoa phieu muon");
			System.out.println("\t0. Quay lai");

			System.out.println("Lua chon cua ban: ");
			int choose = Integer.parseInt(sc.nextLine());
			switch (choose) {
			case 1:
				displayAll();
				break;
			case 2:
				display();
				break;
			case 3:
				delete();
				break;
			case 0:
				return;
			default:
				System.out.println("Lua chon khong hop le, xin chon lai!");
			}
		} while (true);
	}
	
	public static void displayAll() {
		BorrowRecordService.displayAll();
	}
	public static void display() {
		System.out.println("\t\t\tHIEN THI PHIEU MUON SACH");
		System.out.print("Nhap ma phieu muon sach: ");
		String code = sc.nextLine();
		BorrowRecord borrowRecord = BorrowRecordService.findByCode(code);
		if(borrowRecord == null) {
			System.out.println("Phieu muon sach khong ton tai!");
			return;
		}
		
		List<BorrowItem> borrowItems = BorrowItemService.searchByBorrowRecordId(borrowRecord.getId());
		
		BorrowRecordService.display(borrowRecord, borrowItems);
	}
	public static void delete() {
		System.out.println("\t\t\tXOA PHIEU MUON");
		System.out.print("Nhap ma phieu muon sach: ");
		String code = sc.nextLine();
		BorrowRecord borrowRecord = BorrowRecordService.findByCode(code);
		if(borrowRecord == null) {
			System.out.println("Phieu muon sach khong ton tai!");
			return;
		}
		
		List<BorrowItem> borrowItems = BorrowItemService.searchByBorrowRecordId(borrowRecord.getId());
		BorrowRecordService.delete(borrowRecord, borrowItems);
		System.out.println("Xoa phieu thanh cong!");
	}

	
}
