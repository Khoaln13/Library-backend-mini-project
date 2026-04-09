package vn.devpro.miniproject.controller;

import java.util.List;
import java.util.Scanner;

import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.model.Category;
import vn.devpro.miniproject.service.CategoryService;


public class CategoryController {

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
		System.out.println("\t\t\tDANH SACH CHUNG LOAI");
		System.out.printf("%-13s %-50s\n", "Ma chung loai", "Ten chung loai");
		CategoryService.displayAll();
		
	}

	private static void add() {
		System.out.println("\t\t\tNHAP THONG TIN");
		
		System.out.print("Nhap ten chung loai: ");
		String name = sc.nextLine();
		if(CategoryService.isExist(name)) {
			System.out.println("Chung loai da ton tai!");
			return;
		}
		
		int categoryId = LibraryDb.getCategoryId();
		Category category = new Category(categoryId, "C" + String.format("%06d", categoryId), name);
		CategoryService.insert(category);
		LibraryDb.setCategoryId(LibraryDb.getCategoryId() + 1);
		
	}

	private static void edit() {
		
		System.out.println("\t\t\tSUA THONG TIN");
		System.out.println("Nhap ma chung loai");
		String code = sc.nextLine();
		int index = CategoryService.findIndexByCode(code);
		if(index == -1) {
			System.out.println("Chung loai khong ton tai!");
			return;
		}
		
		System.out.print("Nhap ten moi cho chung loai: ");
		String name = sc.nextLine();
		
		Category category = CategoryService.findByIndex(index);
		Category newCategory = new Category(category.getId(), category.getCode(), name);
		CategoryService.update(index, newCategory);
	}

	private static void delete() {
		System.out.println("\t\t\tXOA THONG TIN");
		System.out.println("Nhap ma chung loai");
		String code = sc.nextLine();
		int index = CategoryService.findIndexByCode(code);
		if(index == -1) {
			System.out.println("Chung loai khong ton tai!");
			return;
		}
		
		CategoryService.deleteByIndex(index);
	}

	private static void sortByName() {
		System.out.println("\t\t\tDANH SACH CHUNG LOAI SAP XEP THEO TEN");
		System.out.printf("%-13s %-50s\n", "Ma chung loai", "Ten chung loai");
		
		List<Category> sortByNameCategories = CategoryService.sortByName();
		CategoryService.displayList(sortByNameCategories);
	}
}
