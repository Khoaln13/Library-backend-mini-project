package vn.devpro.miniproject;

import java.util.Scanner;

import vn.devpro.miniproject.controller.AuthorController;
import vn.devpro.miniproject.controller.BookController;
import vn.devpro.miniproject.controller.BorrowRecordController;
import vn.devpro.miniproject.controller.CartController;
import vn.devpro.miniproject.controller.CategoryController;
import vn.devpro.miniproject.controller.ReaderController;
import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.dto.Cart;
import vn.devpro.miniproject.model.Reader;
import vn.devpro.miniproject.service.BookService;
import vn.devpro.miniproject.service.ReaderService;


public class LibraryInit {

	static Scanner sc = new Scanner(System.in);
	static Cart cart = new Cart();

	public static void main(String[] args) {

		LibraryDb.initDb();

		do {
			System.out.println("\t\tCHUONG TRINH QUAN LY THU VIEN");
			System.out.println("Moi chon chuc nang quan ly");
			System.out.println("\t1.Chuc nang cua nguoi quan tri");
			System.out.println("\t2.Doc gia");
			System.out.println("\t0.Thoat");
			System.out.print("Lua chon cua ban: ");
			int choose = Integer.parseInt(sc.nextLine());

			switch (choose) {
			case 1:
				administration();
				break;
			case 2:
				reader();
				break;
			case 0:
				System.out.println("Chuong trinh ket thuc");
				System.exit(0);
			default:
				System.out.println("Lua chon chua hop le, moi chon lai");
			}

		} while (true);
	}

	private static void administration() {
		do {
			System.out.println("\t\tQUAN TRI HE THONG");
			System.out.println("Chon chuc nang quan tri he thong");
			System.out.println("\t1. Cap nhat thong tin sach");
			System.out.println("\t2. Cap nhat thong tin loai sach");
			System.out.println("\t3. Cap nhat thong tin tac gia");
			System.out.println("\t4. Cap nhat thong tin doc gia");
			System.out.println("\t5. Quan ly phieu muon sach");
			System.out.println("\t6. Chuc nang thong ke");
			System.out.println("\t0. Quay lai");

			System.out.println("Lua chon cua ban: ");
			int choose = Integer.parseInt(sc.nextLine());
			switch (choose) {
			case 1:
				BookController.execute();
				break;
			case 2:
				CategoryController.execute();
				break;
			case 3:
				AuthorController.execute();
				break;
			case 4:
				ReaderController.execute();
				break;
			case 5:
				BorrowRecordController.execute();
			case 6: 
				BookController.getStatistics();
				break;
			case 0:
				return;
			default:
				System.out.println("Lua chon khong hop le, xin chon lai");
			}
		} while (true);

	}

	private static void reader() {
		
		Reader reader = new Reader();
		Cart cart = new Cart();
		do {
		System.out.println("Nhap ma doc gia de su dung chuc nang");
		String code = sc.nextLine();
		int index = ReaderService.getIndexByCode(code);
		if( index == -1) {
			System.out.println("Khong tim thay doc gia");
			return;
		}
		
		reader = ReaderService.findByIndex(index);
		}while(reader == null);
		
		do {
			System.out.println("\t\tCHUC NANG DANH CHO DOC GIA");
			System.out.println("Chon chuc nang ");
			System.out.println("\t1. Xem sach");
			System.out.println("\t2. Quan ly gio");
			System.out.println("\t3. Muon sach");
			System.out.println("\t0. Quay lai");

			System.out.println("Lua chon cua ban: ");
			int choose = Integer.parseInt(sc.nextLine());
			switch (choose) {
			case 1:
				BookService.displayAll();
				break;
			case 2:
				CartController.execute(reader, cart);
				break;
			case 3:
				CartController.borrow(reader, cart);
				break;
			case 0:
				reader = null;
				cart.getCart().clear();
				return;
			default:
				System.out.println("Lua chon khong hop le, xin chon lai");
			}
		} while (true);

	}	
}
