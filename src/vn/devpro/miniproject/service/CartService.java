package vn.devpro.miniproject.service;

import java.util.List;

import vn.devpro.miniproject.dto.Cart;
import vn.devpro.miniproject.dto.CartItem;
import vn.devpro.miniproject.model.BorrowItem;
import vn.devpro.miniproject.model.BorrowRecord;

public class CartService {

	public static void display(Cart cart) {
		for(CartItem item : cart.getCart()) {
			item.display();
		}
	}
	
	public static void save(BorrowRecord borrowRecord, List<BorrowItem> borrowItems) {
		BorrowRecordService.insert(borrowRecord);
		for(BorrowItem borrowItem : borrowItems) {
			BorrowItemService.insert(borrowItem);
		}
	}
	
}
