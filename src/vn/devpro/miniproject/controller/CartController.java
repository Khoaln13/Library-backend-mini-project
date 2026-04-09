package vn.devpro.miniproject.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.dto.Cart;
import vn.devpro.miniproject.dto.CartItem;
import vn.devpro.miniproject.model.Book;
import vn.devpro.miniproject.model.BorrowItem;
import vn.devpro.miniproject.model.BorrowRecord;
import vn.devpro.miniproject.model.Reader;
import vn.devpro.miniproject.service.BookService;
import vn.devpro.miniproject.service.BorrowItemService;
import vn.devpro.miniproject.service.BorrowRecordService;
import vn.devpro.miniproject.service.CartService;

public class CartController {

	static Scanner sc = new Scanner(System.in);
	

	public static void execute(Reader reader, Cart cart) {

		do {
			System.out.println("\t\tCAP NHAT GIO SACH");
			System.out.println("Chon mot chuc nang cap nhat");
			System.out.println("\t1. Hien thi gio sach");
			System.out.println("\t2. Them moi");
			System.out.println("\t3. Sua thong tin");
			System.out.println("\t4. Xoa thong tin");
			System.out.println("\t0. Quay lai");

			System.out.println("Lua chon cua ban: ");
			int choose = Integer.parseInt(sc.nextLine());
			switch (choose) {
			case 1:
				display(cart);
				break;
			case 2:
				add(reader, cart);
				break;
			case 3:
				edit(reader, cart);
				break;
			case 4:
				delete(cart);
				break;

			case 0:
				return;
			default:
				System.out.println("Lua chon khong hop le, xin chon lai!");
			}
		} while (true);
	}

	private static void display(Cart cart) {
		System.out.println("\t\t\tGIO SACH CUA BAN");
		System.out.printf("%-40s %-25s %-25s\n", "Ten sach", "Ten tac gia", "Loai sach");
		CartService.display(cart);
	}

	private static void add(Reader reader, Cart cart) {
		List<Book> books = BookService.getAll();
		List<BorrowRecord> borrowedRecords = BorrowRecordService.findByReaderId(reader.getId());
		List<BorrowItem> borrowedItems = new ArrayList<BorrowItem>();

		// Check loi so luong
		int ableToBorrow = 0;
		if (borrowedRecords != null) {
			for (BorrowRecord borrowedRecord : borrowedRecords) {
				List<BorrowItem> resultSearch = BorrowItemService.searchByBorrowRecordId(borrowedRecord.getId());
				for (BorrowItem item : resultSearch) {
					borrowedItems.add(item);
				}
			}
			// Tinh so sach co the muon
			ableToBorrow = reader.isStudent() ? 8 - (borrowedItems.size() + cart.getCart().size())
					: 5 - (borrowedItems.size() + cart.getCart().size());
		} else {
			ableToBorrow = reader.isStudent() ? 8 : 5;
		}

		if (ableToBorrow == 0) {
			System.out.println("Ban khong the muon them sach vi so luong sach trong gio va da muon dat gioi han!");
			return;
		}

		if (3 - cart.getCart().size() == 0) {
			System.out.println("Ban khong the them sach cho luot muon hien tai!");
			return;
		}
		
		// -> thoa man dieu kien:
		//	+ Chi duoc muon 8 quyen neu la sinh vien, 5 quyen neu khong phai (so slot = so trong gio + so da muon)
		//	+ Moi lan chi duoc muon toi da 3 quyen
		System.out.print("Nhap ma sach muon muon: ");
		String code = sc.nextLine();
		int index = BookService.getIndexByCode(code);
		if (index == -1) {
			System.out.println("Sach khong ton tai!");
			return;
		}
		
		Book book = BookService.findByIndex(index);
		
		//Check xem sach da co trong gio hay da muon chua

		for(CartItem item : cart.getCart()) {
			if(item.getBookId() == book.getId()) {
				System.out.println("Sach da co trong gio");
				return;
			}
		}
		
		for(BorrowItem item : borrowedItems) {
			if(item.getBookId() == book.getId()) {
				System.out.println("Sach da muon chua tra");
				return;
			}
		}
		
		//Check xem sach co con san trong thu vien hay khong
		
		for(Book item : books) {
			if(item.getId() == book.getId() && item.getQuantity() == 0) {
				System.out.println("Sach " + item.getName() + " hien da het!");
				return;
			}
		}
		
		//->thoa man dieu kien:
		//	+ Sach phai con trong thu vien, chua muon, chua co trong gio
		
		//==> Tat ca OK -> Them vao gio
		
		CartItem newCartItem = new CartItem(book.getId(), 1); // -> Moi cuon duoc muon 1
		cart.getCart().add(newCartItem);
		System.out.println("Them vao gio thanh cong!");
	}

	private static void edit(Reader reader, Cart cart) {
		System.out.println("\t\t\tTHAY DOI THONG TIN GIO HANG ");
		
		if(cart.getCart().size() == 0) {
			System.out.println("Hien tai trong gio chua co sach, hay them sach!");
			return;
		}
		System.out.println("\t\tDANH SACH CAC SACH CO TRONG GIO HIEN TAI");
		System.out.printf("%-10s %-40s\n", "Ma sach", "Ten sach");
		for(CartItem cartItem : cart.getCart()) {
			Book book = BookService.getById(cartItem.getBookId());
			System.out.printf("%-10s %-40s\n", book.getCode(), book.getName());
		}
		
		System.out.print("Nhap ma sach ban muon thay doi: ");
		String bookCode = sc.nextLine();
		
		Book updateBook = null;
		int index = -1;
		for(int i = 0 ; i < cart.getCart().size() ; i++) {
			Book book = BookService.getById(cart.getCart().get(i).getBookId());
			if(book.getCode().equals(bookCode)) {
				updateBook = book;
				index = i;
			}
		}
		 if(updateBook == null || index == -1 ) {
			 System.out.println("Sach khong co trong gio!");
			 return;
		 }
		 //Chon xoa sach hay sua sach trong gio
		 System.out.print("Chon: 1-Xoa sach khoi gio; 2-Thay sach bang sach khac: ");
		 int choose = Integer.parseInt(sc.nextLine());
		 
		 if(choose == 1) {
			 cart.getCart().remove(index);
			 System.out.println("Xoa sach khoi gio thanh cong");
			 
		 } else if( choose == 2) {
		 
		 System.out.print("Nhap ma sach ban muon thay the cho sach '" + updateBook.getName() + "' trong gio: ");
		String newBookCode = sc.nextLine();
		
		int newBookIndex = BookService.getIndexByCode(newBookCode);
		
		if(newBookIndex == -1) {
			System.out.println("Sach khong ton tai!");
			return;
		}
		Book newBook = BookService.findByIndex(newBookIndex);

		//Check xem sach da co trong gio hay da muon chua

		List<Book> books = BookService.getAll();
		List<BorrowRecord> borrowedRecords = BorrowRecordService.findByReaderId(reader.getId());
		List<BorrowItem> borrowedItems = new ArrayList<BorrowItem>();

		
		if (borrowedRecords != null) {
			for (BorrowRecord borrowedRecord : borrowedRecords) {
				List<BorrowItem> resultSearch = BorrowItemService.searchByBorrowRecordId(borrowedRecord.getId());
				for (BorrowItem item : resultSearch) {
					borrowedItems.add(item);
				}
			}
		} 
				for(CartItem item : cart.getCart()) {
					if(item.getBookId() == newBook.getId()) {
						System.out.println("Sach da co trong gio");
						return;
					}
				}
				
				for(BorrowItem item : borrowedItems) {
					if(item.getBookId() == newBook.getId()) {
						System.out.println("Sach da muon chua tra");
						return;
					}
				}
				
				//Check xem sach co con san trong thu vien hay khong
				
				for(Book item : books) {
					if(item.getId() == newBook.getId() && item.getQuantity() == 0) {
						System.out.println("Sach '" + item.getName() + "' hien da het!");
						return;
					}
				}
				
		CartItem newCartItem = new CartItem (newBook.getId(), 1);
		cart.getCart().set(index,newCartItem);
		System.out.println("Thay doi thanh cong!");
		 } else {
			 System.out.println("Chuc nang cap nhat khong hop le!");
			 return;
		 }
	}

	private static void delete(Cart cart) {
		System.out.println("\t\t\tXOA TOAN BO GIO HANG HIEN TAI");
		cart.getCart().clear();
		System.out.println("Xoa thanh cong!");
	}
	
	public static void borrow(Reader reader, Cart cart) {
		System.out.println("\t\t\tDANG KY MUON SACH");
		List<Book> books = BookService.getAll();
		//check lai xem sach co con hay khong
		if(cart.getCart().size() == 0) {
			System.out.println("Khong co sach trong gio de dang ky muon!");
			return;
		}
		for(CartItem cartItem : cart.getCart()) {
			for(Book book : books) {
				if(book.getId() == cartItem.getBookId() && book.getQuantity() == 0) {
					System.out.println("Sach '" + book.getName() + "' hien da het!");
					return;
				}
			}
			
		}
		
		System.out.print("Nhap ngay hen tra sach (yyyy-MM-dd): ");
		LocalDate returnDate = null;
		try {
		String day = sc.nextLine();
		returnDate = LocalDate.parse(day);
		if(returnDate.compareTo(LocalDate.now()) <= 0) {
			System.out.println("Ngay tra phai sau ngay hom nay!");
			return;
		}
		} catch (Exception e) {
			System.out.println("Hay nhap dung dinh dang yyyy-MM-dd (VD: 2026-03-24)");
			return;
		} 
		
		int borrowRecordId = LibraryDb.getBorrowRecordId();
		BorrowRecord borrowRecord = new BorrowRecord(borrowRecordId, "BR" + 
							String.format("%06d", borrowRecordId), reader.getId(), LocalDate.now(), returnDate);
		List<BorrowItem> borrowItems = new ArrayList<BorrowItem>();
		int borrowItemId = LibraryDb.getBorrowItemId();
		for(CartItem cartItem : cart.getCart()) {
			borrowItems.add(new BorrowItem(borrowItemId, cartItem.getBookId(), 
					cartItem.getQuantity(), borrowRecord.getId()));
			borrowItemId++;
		}
		
		//Luu vao database that
		CartService.save(borrowRecord, borrowItems);
		LibraryDb.setBorrowRecordId(borrowRecordId + 1);
		LibraryDb.setBorrowItemId(borrowItemId + 1);
		cart.getCart().clear();
		System.out.println("Tao phieu muon sach thanh cong");
	}

}
