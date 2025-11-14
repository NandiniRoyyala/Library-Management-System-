package com.nt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class CartModule {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private int quantity;
	private double totalprice;
	
	
	@ManyToOne
	@JoinColumn(name="book_id",updatable=false)
	private BooksModule booksModule;
	
	@ManyToOne
	@JoinColumn(name="book_id",updatable=false)
	private Custmer custmer;

	public CartModule(Custmer custmer2, BooksModule books, int quanitity) {
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getTotalprice() {
		return totalprice;
	}

	public void setTotalprice(double totalprice) {
		this.totalprice = totalprice;
	}

	public BooksModule getBooksModule() {
		return booksModule;
	}

	public void setBooksModule(BooksModule booksModule) {
		this.booksModule = booksModule;
	}

	public Custmer getCustmer() {
		return custmer;
	}

	public void setCustmer(Custmer custmer) {
		this.custmer = custmer;
	}
	
}
