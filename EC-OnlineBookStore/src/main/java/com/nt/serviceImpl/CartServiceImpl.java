package com.nt.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.BooksModule;
import com.nt.entity.CartModule;
import com.nt.entity.Custmer;
import com.nt.exceptions.BookIdNotFoundException;
import com.nt.exceptions.CustmerIDNotFoundException;
import com.nt.repository.BooksModuleRepo;
import com.nt.repository.CartModulerepo;
import com.nt.repository.CustmerRepoo;
import com.nt.service.Cartservice;
@Service
public class CartServiceImpl implements Cartservice{
	@Autowired
	private CartModulerepo cartModulerepo;
	@Autowired
	private CustmerRepoo custmerRepoo;
	@Autowired
	private BooksModuleRepo booksModuleRepo;
	@Override
	public CartModule AddToCart(long custemerId, long bookid, int quanitity) {
		Custmer custmer=custmerRepoo.findById(custemerId).orElseThrow(()->new CustmerIDNotFoundException("custmer"));
		
		BooksModule books=booksModuleRepo.findById(bookid).orElseThrow(()->new BookIdNotFoundException("books"));
		
		CartModule cart= cartModulerepo.findByCustmerAndBooksModule(custmer,books);
		
		if(cart!=null) {
			cart.setQuantity(cart.getQuantity()+ quanitity);
		}
		else
		{
			cart=new CartModule(custmer,books,quanitity);
		}
		cart.setTotalprice(cart.getQuantity()*books.getBookPrice());
		
		return cartModulerepo.save(cart);
	}

}
