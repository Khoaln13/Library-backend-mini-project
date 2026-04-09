package vn.devpro.miniproject.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import vn.devpro.miniproject.database.LibraryDb;
import vn.devpro.miniproject.model.Category;

public class CategoryService {

	public static List<Category> getAll(){
		return LibraryDb.getCategories();
	}
	
	public static void displayAll() {
		List<Category> categories = CategoryService.getAll();
		for(Category category : categories) {
			category.display();
		}
	}
	
	public static void displayList(List<Category> categories) {
		 
		for(Category category : categories) {
			category.display();
		}
	}
	
	public static int findIndexByCode(String code) {
		List<Category> categories = CategoryService.getAll();
		for(int index = 0; index < categories.size(); index++) {
			if(categories.get(index).getCode().trim().equals(code.trim())) {
				return index;
			}
		}
		return -1;
	}
	
	public static Category findByIndex(int index) {
		return LibraryDb.getCategories().get(index);
	}
	
	public static Category findById(int id) {
		List<Category> categories = CategoryService.getAll();
		for(Category category : categories) {
			if(category.getId() == id) {
				return category;
			}
		}
		return null;
	}
	
	public static Category findByCode(String code) {
		List<Category> categories = CategoryService.getAll();
		for(Category category : categories) {
			if(category.getCode().trim().equals(code.trim())) {
				return category;
			}
		}
		return null;
	}
	public static boolean isExist(String name) {
		List<Category> categories = CategoryService.getAll();
		for(Category category : categories) {
			if(category.getName().trim().equalsIgnoreCase(name.trim())) {
				return true;
			}
		}
		return false;
	}
	
	public static void insert( Category category) {
		LibraryDb.getCategories().add(category);
		System.out.println("Them thanh cong!");
	}
	
	public static void update(int index, Category category) {
		
		if(CategoryService.isExist(category.getName())){
			System.out.println("Khong the cap nhat do trung thong tin!");
			return;
		}
		
		if(CategoryService.findByIndex(index) == null) {
			System.out.println("Loi co so du lieu!");
			return;
		}
		
		LibraryDb.getCategories().set(index, category);
		System.out.println("Cap nhat thanh cong!");
	}
	
	public static void deleteByIndex(int index) {
		if(CategoryService.findByIndex(index) == null) {
			System.out.println("Loi co so du lieu!");
			return;
		}
		
		LibraryDb.getCategories().remove(index);
		System.out.println("Xoa thanh cong!");
	}
	
	public static List<Category> sortByName(){
		List<Category> categories = new ArrayList<Category>(LibraryDb.getCategories());
		Collections.sort(categories, new Comparator<Category>() {
			@Override
		public int compare(Category o1, Category o2) {
			return o1.getName().compareToIgnoreCase(o2.getName());
		}});
		
		return categories;
	}
	
}
