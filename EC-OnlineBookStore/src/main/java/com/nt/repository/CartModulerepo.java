package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.BooksModule;
import com.nt.entity.CartModule;
import com.nt.entity.Custmer;

public interface CartModulerepo extends JpaRepository<CartModule, Long> {

	CartModule findByCustmerAndBooksModule(Custmer custmer, BooksModule books);

}
