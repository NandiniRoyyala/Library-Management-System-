package com.nt.service;

import com.nt.entity.CartModule;

public interface Cartservice {
	public CartModule AddToCart(long custemerId,long bookid,int quanitity);

}
