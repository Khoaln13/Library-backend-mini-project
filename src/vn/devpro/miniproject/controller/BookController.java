package vn.devpro.miniproject.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.model.Author;
import vn.devpro.miniproject.model.Book;
import vn.devpro.miniproject.model.BorrowItem;
import vn.devpro.miniproject.model.BorrowRecord;
import vn.devpro.miniproject.model.Category;
import vn.devpro.miniproject.model.Reader;
import vn.devpro.miniproject.service.AuthorService;
import vn.devpro.miniproject.service.BookService;
import vn.devpro.miniproject.service.BorrowItemService;
import vn.devpro.miniproject.service.BorrowRecordService;
import vn.devpro.miniproject.service.CategoryService;
import vn.devpro.miniproject.service.ReaderService;

public class BookController {

	static Scanner sc = new Scanner(System.in);

	public static void execute() {
		do {
			System.out.println("\t\tCAP NHAT THONG TIN SACH");
			System.out.println("Chon mot chuc nang cap nhat");
			System.out.println("\t1. Hien thi danh sach");
			System.out.println("\t2. Them moi");
			System.out.println("\t3. Sua thong tin");
			System.out.println("\t4. Xoa thong tin");
			System.out.println("\t5. Sap xep dan sach theo ten");
			System.out.println("\t6. Tim kiem theo chung loai");
			System.out.println("\t7. Tim kiem theo tac gia");
			System.out.println("\t8. Tim kiem theo tu khoa ten");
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
			case 6:
				searchByCategory();
				break;
			case 7:
				searchByAuthor();
				break;
			case 8:
				searchByNameWithKeyWord();
				break;

			case 0:
				return;
			default:
				System.out.println("Lua chon khong hop le, xin chon lai!");
			}
		} while (true);
	}

	private static void display() {
		System.out.println("\t\t\t\tDANH SACH SACH");
		System.out.printf("%-10s %-40s %-25s %-20s %-8s %-8s\n", "Ma sach", "Ten sach", "Ten tac gia", "Loai sach",
				"So trang", "So luong");
		BookService.displayAll();
	}

	private static void add() {
		System.out.println("\t\t\tTHEM THONG TIN");
		System.out.print("Nhap ten sach: ");
		String name = sc.nextLine();
		if (BookService.isExist(name)) {
			System.out.println("Sach da ton tai");
			return;
		}
		System.out.print("Nhap ma tac gia: ");
		String authorCode = sc.nextLine();
		Author author = AuthorService.findByCode(authorCode);
		if (author == null) {
			System.out.println("Tac gia khong ton tai");
			return;
		}

		System.out.print("Nhap ma chung loai: ");
		String categoryCode = sc.nextLine();
		Category category = CategoryService.findByCode(categoryCode);
		if (category == null) {
			System.out.println("Chung loai sach khong ton tai!");
			return;
		}

		System.out.print("Nhap so trang sach: ");
		int numberOfPages = Integer.parseInt(sc.nextLine());
		if (numberOfPages < 1) {
			System.out.println("So trang sach khong hop le!");
			return;
		}

		System.out.print("Nhap so luong: ");
		int quantity = Integer.parseInt(sc.nextLine());
		if (quantity < 1) {
			System.out.println("So luong sach khong hop le!");
			return;
		}
		int bookId = LibraryDb.getBookId();
		Book book = new Book(bookId, "B" + String.format("%06d", bookId), name, author.getId(), category.getId(),
				numberOfPages, quantity);
		BookService.insert(book);
	}

	private static void edit() {
		System.out.println("\t\t\tSUA THONG TIN");
		System.out.print("Nhap ma sach: ");
		String code = sc.nextLine();
		int index = BookService.getIndexByCode(code);
		if (index == -1) {
			System.out.println("Sach khong ton tai");
			return;
		}

		Book book = BookService.findByIndex(index);
		Book newBook = new Book(book.getId(), book.getCode(), book.getName(), book.getAuthorId(), book.getCategoryId(),
				book.getNumberOfPages(), book.getQuantity());
		int choose;

		System.out.print("Ban muon sua ten sach? 1-co, 0-khong: ");
		choose = Integer.parseInt(sc.nextLine());
		if (choose == 1) {
			System.out.print("Nhap ten sach: ");
			String name = sc.nextLine();
			if (BookService.isExist(name)) {
				System.out.println("Sach da ton tai!");
				return;
			}

			newBook.setName(name);
		}

		System.out.print("Ban muon sua tac gia cua sach? 1-co, 0-khong: ");
		choose = Integer.parseInt(sc.nextLine());
		if (choose == 1) {
			System.out.println("Nhap ma tac gia: ");
			String authorCode = sc.nextLine();
			Author author = AuthorService.findByCode(authorCode);
			if (author == null) {
				System.out.println("Tac gia khong ton tai!");
				return;
			}

			newBook.setAuthorId(author.getId());
		}

		System.out.print("Ban muon sua chung loai cua sach? 1-co, 0-khong: ");
		choose = Integer.parseInt(sc.nextLine());
		if (choose == 1) {
			System.out.println("Nhap ma chung loai: ");
			String categoryCode = sc.nextLine();
			Category category = CategoryService.findByCode(categoryCode);
			if (category == null) {
				System.out.println("Chung loai sach khong ton tai!");
				return;
			}

			newBook.setCategoryId(category.getId());
		}

		System.out.print("Ban muon sua so trang cua sach? 1-co, 0-khong: ");
		choose = Integer.parseInt(sc.nextLine());
		if (choose == 1) {
			System.out.print("Nhap so trang sach: ");
			int numberOfPages = Integer.parseInt(sc.nextLine());
			if (numberOfPages < 1) {
				System.out.println("So trang sach khong hop le!");
				return;
			}

			newBook.setNumberOfPages(numberOfPages);
		}

		System.out.print("Ban muon sua so luong cua sach? 1-co, 0-khong: ");
		choose = Integer.parseInt(sc.nextLine());
		if (choose == 1) {
			System.out.print("Nhap so luong: ");
			int quantity = Integer.parseInt(sc.nextLine());
			if (quantity < 1) {
				System.out.println("So luong sach khong hop le!");
				return;
			}

			newBook.setQuantity(quantity);
		}

		BookService.update(index, newBook);

	}

	private static void delete() {
		System.out.println("\t\t\tXOA THONG TIN");
		System.out.print("Nhap ma sach: ");
		String code = sc.nextLine();
		int index = BookService.getIndexByCode(code);
		if (index == -1) {
			System.out.println("Sach khong ton tai");
			return;
		}

		BookService.deleteByIndex(index);
	}

	private static void sortByName() {
		System.out.println("\t\t\t\tDANH SACH SACH SAP XEP THEO TEN");
		System.out.printf("%-10s %-40s %-25s %-20s %-8s %-8s\n", "Ma sach", "Ten sach", "Ten tac gia", "Loai sach",
				"So trang", "So luong");
		List<Book> sortByNameBooks = BookService.sortByName();
		BookService.displayList(sortByNameBooks);

	}

	private static void searchByCategory() {
		System.out.println("\t\tTIM KIEM SACH THEO CHUNG LOAI");
		System.out.print("Nhap ma chung loai: ");
		String categoryCode = sc.nextLine();
		Category category = CategoryService.findByCode(categoryCode);
		if (category == null) {
			System.out.println("Chung loai sach khong ton tai!");
			return;
		}

		List<Book> searchedBook = BookService.searchByCategory(category.getId());
		System.out.println("\t\tDANH SACH CAC SACH THEO CHUNG LOAI: " + category.getName().toUpperCase());
		System.out.printf("%-10s %-40s %-25s %-20s %-8s %-8s\n", "Ma sach", "Ten sach", "Ten tac gia", "Loai sach",
				"So trang", "So luong");
		BookService.displayList(searchedBook);

	}

	private static void searchByAuthor() {
		System.out.println("\t\tTIM KIEM SACH THEO TAC GIA");
		System.out.print("Nhap ma tac gia: ");
		String authorCode = sc.nextLine();
		Author author = AuthorService.findByCode(authorCode);
		if (author == null) {
			System.out.println("Tac gia khong ton tai!");
			return;
		}

		List<Book> searchedBook = BookService.searchByAuthor(author.getId());
		System.out.println("\t\tDANH SACH CAC SACH THEO TAC GIA: " + author.getFirstname().toUpperCase() + " "
				+ author.getLastname().toUpperCase());
		System.out.printf("%-10s %-40s %-25s %-20s %-8s %-8s\n", "Ma sach", "Ten sach", "Ten tac gia", "Loai sach",
				"So trang", "So luong");
		BookService.displayList(searchedBook);
	}

	private static void searchByNameWithKeyWord() {
		System.out.println("\t\tTIM KIEM THEO KEYWORD (TEN SACH)");
		System.out.print("Nhap tu khoa: ");
		String keyword = sc.nextLine();

		List<Book> searchedBooks = BookService.searchByNameWithKeyWord(keyword);

		System.out.println("\t\t\t\tDANH SACH SACH TIM KIEM THEO KEYWORD (TEN SACH)");
		System.out.printf("%-10s %-40s %-25s %-20s %-8s %-8s\n", "Ma sach", "Ten sach", "Ten tac gia", "Loai sach",
				"So trang", "So luong");
		BookService.displayList(searchedBooks);
	}

	public static void getStatistics() {
		do {
			System.out.println("\t\tCHUC NANG THONG KE SACH");
			System.out.println("Chon mot chuc nang cap nhat");
			System.out.println("\t1. Thong ke sach theo tung chung loai");
			System.out.println("\t2. Thong ke sach theo tung tac gia");
			System.out.println("\t3. Thong ke sach dang duoc cho muon");
			System.out.println("\t4. Thong ke sach co the cho muon");
			System.out.println("\t5. Thong ke sach da duoc cho muon theo doc gia");
			System.out.println("\t0. Quay lai");

			System.out.println("Lua chon cua ban: ");
			int choose = Integer.parseInt(sc.nextLine());
			switch (choose) {
			case 1:
				groupByCategory();
				break;
			case 2:
				groupByAuthor();
				break;
			case 3:
				groupBorrowedBook();
				break;
			case 4:
				getAbleToBorrowBooks();
				break;
			case 5:
				groupBorrowedBookByReader();
				break;

			case 0:
				return;
			default:
				System.out.println("Lua chon khong hop le, xin chon lai!");
			}
		} while (true);

	}

	private static void groupByCategory() {
		System.out.println("\t\t\tTHONG KE DANH SACH SACH THEO CHUNG LOAI");
		List<Category> categories = CategoryService.getAll();
		List<Book> groupedBooks = new ArrayList<Book>();
		for (Category category : categories) {
			groupedBooks = BookService.groupByCategory(category.getId());

			System.out.println("Chung loai: " + category.getName());
			System.out.printf("%-10s %-40s %-25s %-20s %-8s %-8s\n", "Ma sach", "Ten sach", "Ten tac gia", "Loai sach",
					"So trang", "So luong");
			BookService.displayList(groupedBooks);
		}
	}

	private static void groupByAuthor() {
		System.out.println("\t\t\tTHONG KE DANH SACH SACH THEO TAC GIA");
		List<Author> authors = AuthorService.getAll();
		List<Book> groupedBooks = new ArrayList<Book>();
		for (Author author : authors) {
			groupedBooks = BookService.groupByAuthor(author.getId());

			System.out.println("Tac gia: " + author.getFirstname() + " " + author.getLastname());
			System.out.printf("%-10s %-40s %-25s %-20s %-8s %-8s\n", "Ma sach", "Ten sach", "Ten tac gia", "Loai sach",
					"So trang", "So luong");
			BookService.displayList(groupedBooks);
		}
	}

	private static void groupBorrowedBook() {
		System.out.println("\t\t\tTHONG KE CAC SACH DANG DUOC CHO MUON");

		List<BorrowItem> borrowedItems = LibraryDb.getBorrowItems();

		// Lay danh sach cac sach dang co nguoi muon
		List<Book> borrowedBooks = new ArrayList<Book>();
		for (BorrowItem borrowItem : borrowedItems) {
			Book book = BookService.getById(borrowItem.getBookId());
			int existInBorrowedBooks = 0;
			for (Book borrowedBook : borrowedBooks) {
				if (borrowedBook.getId() == book.getId()) {
					existInBorrowedBooks = 1;
				}
			}
			if (existInBorrowedBooks == 0) {
				borrowedBooks.add(book);
			}
		}

		// Duyet qua tung sach co trong danh sach sach dang co nguoi muon
		for (Book borrowedBook : borrowedBooks) {
			// Lay ten tac gia de hien thi
			Author author = AuthorService.findById(borrowedBook.getAuthorId());
			System.out.printf("%-40s (%-25s) : %-25s\n", borrowedBook.getName(),
					author.getFirstname() + " " + author.getLastname(), "Danh sach nguoi muon");
			// Hien thi danh sach nhung nguoi muon sach
			for (BorrowItem borrowItem : borrowedItems) {
				// Duyet voi cac ban ghi co bookId = id cua sach hien tai
				if (borrowItem.getBookId() == borrowedBook.getId()) {
					BorrowRecord borrowRecord = BorrowRecordService.findById(borrowItem.getBorrowRecordId());
					Reader reader = ReaderService.findById(borrowRecord.getReaderId());
						System.out.printf("%-70s %-25s\n", "", reader.getFirstname() + " " + reader.getLastname());
				}
			}
		}
	}

	public static void getAbleToBorrowBooks() {
		List<Book> books = BookService.getAll();
		List<Book> ableToBorrowBooks = new ArrayList<Book>();
		for (Book book : books) {
			if (book.getQuantity() > 0) {
				ableToBorrowBooks.add(book);
			}
		}

		System.out.println("\t\t\tDANH SACH CAC SACH CO THE MUON");

		System.out.printf("%-10s %-40s %-25s %-20s %-8s %-8s\n", "Ma sach", "Ten sach", "Ten tac gia", "Loai sach",
				"So trang", "So luong");
		BookService.displayList(ableToBorrowBooks);
	}

	public static void groupBorrowedBookByReader() {
		List<BorrowRecord> borrowRecords = LibraryDb.getBorrowRecords();
		List<Reader> readers = new ArrayList<Reader>();

		for (BorrowRecord borrowRecord : borrowRecords) {
			int existInReaders = 0;
			for (int i = 0; i < readers.size(); i++) {
				if (readers.get(i).getId() == borrowRecord.getReaderId()) {
					existInReaders = 1;
				}
			}
			if (existInReaders == 0) {
				Reader reader = ReaderService.findById(borrowRecord.getReaderId());
				readers.add(reader);
			}
		}

		System.out.println("\t\t\tTHONG KE CAC SACH DA MUON THEO NGUOI MUON");
		System.out.printf("%-25s %-40s %-25s\n", "Nguoi muon", "Ten sach", "Ten tac gia");
		// Duyet tren tat ca cac doc gia
		for (Reader reader : readers) {
			System.out.printf("%-25s %-66s\n", reader.getFirstname() + " " + reader.getLastname(), "");
			// Tim tat ca phieu muon cua moi doc gia
			List<BorrowRecord> borrowRecordsOfReader = BorrowRecordService.findByReaderId(reader.getId());
			for (BorrowRecord record : borrowRecordsOfReader) {
				// Lay tat ca cac item chua id cua sach da muon tren moi phieu
				List<BorrowItem> items = BorrowItemService.searchByBorrowRecordId(record.getId());
				for (BorrowItem item : items) {
					// Tim sach dua vao id sach tren item
					Book book = BookService.getById(item.getBookId());
					Author author = AuthorService.findById(book.getAuthorId());
					// Hien thi sach
					System.out.printf("%-25s %-40s %-25s\n", "", book.getName(),
							author.getFirstname() + " " + author.getLastname());
				}
			}
		}
	}
}
