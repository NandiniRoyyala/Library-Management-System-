package com.nt.service;

import java.util.List;
import java.util.Optional;

import com.nt.entity.Book;

public interface BookService {

	Book custmerSaveBooks(Book book);

	List<Book> getAllBooks();

	Optional<Book> getBookById(Long id);

	Book updateBook(Long id, Book updatedBook);

	boolean deleteBook(Long id);

}
