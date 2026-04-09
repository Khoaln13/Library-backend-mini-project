package vn.devpro.miniproject.dto;

import java.util.ArrayList;
import java.util.List;

public class Cart {

	List<CartItem> cartItems = new ArrayList<CartItem>();
	
	public List<CartItem> getCart(){
		return cartItems;
	}
	
}
