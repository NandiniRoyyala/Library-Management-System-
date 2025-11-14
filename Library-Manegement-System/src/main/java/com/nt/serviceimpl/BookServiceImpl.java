package com.nt.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Book;
import com.nt.repository.BookRepository;
import com.nt.service.BookService;
@Service
       public class BookServiceImpl implements BookService {
       @Autowired
       private BookRepository repo;

           @Override
            public Book custmerSaveBooks(Book book) {
          Book bookModule = repo.save(book);
	
	       return bookModule;

   }

        @Override
       public List<Book> getAllBooks() {
        return repo.findAll();
   }

		@Override
		public Optional<Book> getBookById(Long id) {
			  return repo.findById(id);
		}

		@Override
		public Book updateBook(Long id, Book updatedBook) {
		      return repo.findById(id)
		                .map(book -> {
		                    book.setTitle(updatedBook.getTitle());
		                    book.setAuthor(updatedBook.getAuthor());
		                    book.setCategory(updatedBook.getCategory());
		                    book.setQuantity(updatedBook.getQuantity());
		                    return repo.save(book);
		                }).orElse(null);
		    }

		@Override
		public boolean deleteBook(Long id) {
		     if (repo.existsById(id)) {
		            repo.deleteById(id);
		            return true;
		        }
		        return false;
		    }
		}


	
