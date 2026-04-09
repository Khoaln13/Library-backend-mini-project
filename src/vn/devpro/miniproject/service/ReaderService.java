package vn.devpro.miniproject.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.model.Reader;

public class ReaderService {

	public static List<Reader> getAll() {
		return LibraryDb.getReaders();
	}

	public static void displayAll() {
		List<Reader> readers = ReaderService.getAll();
		for (Reader reader : readers) {
			reader.display();
		}
	}
	
	public static void displayList(List<Reader> readers) {
		
		for (Reader reader : readers) {
			reader.display();
		}
	}

	public static boolean isExist(String firstname, String lastname, String gender, LocalDate dateOfBirth,
			boolean isStudent) {
		List<Reader> readers = ReaderService.getAll();
		for (Reader reader : readers) {
			if (reader.getFirstname().equalsIgnoreCase(firstname) && reader.getLastname().equalsIgnoreCase(lastname)
					&& reader.getGender().equalsIgnoreCase(gender) && reader.isStudent() == isStudent
					&& reader.getDateOfBirth().equals(dateOfBirth)) {
				return true;
			}
		}
		return false;
	}

	public static int getIndexByCode(String code) {
		List<Reader> readers = ReaderService.getAll();
		for (int index = 0; index < readers.size(); index++) {
			if (readers.get(index).getCode().equals(code)) {
				return index;
			}
		}
		return -1;
	}

	public static Reader findByIndex(int index) {
		return LibraryDb.getReaders().get(index);
	}

	public static void insert(Reader reader) {
		LibraryDb.getReaders().add(reader);
		System.out.println("Them thanh cong!");
	}

	public static void update(int index, Reader reader) {
		if (ReaderService.isExist(reader.getFirstname(), reader.getLastname(), reader.getGender(),
				reader.getDateOfBirth(), reader.isStudent())) {
			System.out.println("Khong the sua vi trung thong tin!");
			return;
		}
		if (ReaderService.findByIndex(index) == null) {
			System.out.println("Loi co so du lieu!");
			return;
		}

		LibraryDb.getReaders().set(index, reader);
		System.out.println("Cap nhat thanh cong!");

	}
	
	public static void deleteByIndex(int index) {
		if (ReaderService.findByIndex(index) == null) {
			System.out.println("Loi co so du lieu!");
			return;
		}else {
			LibraryDb.getReaders().remove(index);
			System.out.println("Xoa thanh cong!");
		}
	}
	
	public static List<Reader> sortByName() {
		List<Reader> readers = new ArrayList<>(ReaderService.getAll());
		Collections.sort(readers, new Comparator<Reader>() {
			@Override
		public int compare(Reader o1, Reader o2) {
			return o1.getLastname().compareToIgnoreCase(o2.getLastname());
		}} );
		
		return readers;
	}

	public static Reader findById(int id) {
		List<Reader> readers = ReaderService.getAll();
		for(Reader reader : readers) {
			if(reader.getId() == id) {
				return reader;
			}
		}
		return null;
	}
}
