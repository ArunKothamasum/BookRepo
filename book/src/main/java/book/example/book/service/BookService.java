package book.example.book.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import book.example.book.Bookrepository.BookRepo;
import book.example.book.Model.Books;

@Service
public class BookService {

	@Autowired
	BookRepo bookRepo;

	public List<Books> getAllBooks() {

		return bookRepo.findAll();
	}

	public Optional<Books> getBookById(Long id) {
		return bookRepo.findById(id);
	}

	public Books createBook(Books book) {
		return bookRepo.save(book);
	}

	public Books updateBook(Long id, Books book) {
		return bookRepo.save(book);
	}

	public void deleteBook(Long id) {
		bookRepo.deleteById(id);
	}

}
