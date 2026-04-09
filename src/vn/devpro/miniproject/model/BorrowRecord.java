package vn.devpro.miniproject.model;

import java.time.LocalDate;

import vn.devpro.miniproject.service.ReaderService;

public class BorrowRecord {

	private int id;
	private String code;
	private int readerId;
	private LocalDate borrowDate;
	private LocalDate returnDate;
	
	public void display() {
		Reader reader = ReaderService.findById(this.readerId);
		String readerCode = reader == null ? "" : reader.getCode();
		String readerName = reader == null ? "" : (reader.getFirstname() + " " + reader.getLastname());
		System.out.println("TRUNG TAM TT THU VIEN");
		System.out.println("TRUONG DAI HOC DEVPRO");
		System.out.println("\t\t\t\t\tPHIEU MUON SACH");
		System.out.println("\tMa phieu: " + this.code);
		System.out.println("\tMa doc gia: " + readerCode);
		System.out.println("\tHo va ten doc gia: " + readerName);
		System.out.println("\tNgay muon sach: " + this.borrowDate);
		System.out.println("\tDanh sach cac sach cho muon");
		System.out.printf("%-40s %-25s %-25s %-8s %-12s\n", "Ten sach", "Ten tac gia",
				"Loai sach", "So luong", "Ngay hen tra");
	}

	public BorrowRecord() {
		super();
	}
	public BorrowRecord(int id, String code, int readerId, LocalDate borrowDate, LocalDate returnDate) {
		super();
		this.id = id;
		this.code = code;
		this.readerId = readerId;
		this.borrowDate = borrowDate;
		this.returnDate = returnDate;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public int getReaderId() {
		return readerId;
	}
	public void setReaderId(int readerId) {
		this.readerId = readerId;
	}
	public LocalDate getBorrowDate() {
		return borrowDate;
	}
	public void setBorrowDate(LocalDate borrowDate) {
		this.borrowDate = borrowDate;
	}
	public LocalDate getReturnDate() {
		return returnDate;
	}
	public void setReturnDate(LocalDate returnDate) {
		this.returnDate = returnDate;
	}
}
