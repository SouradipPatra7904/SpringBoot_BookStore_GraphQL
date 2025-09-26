package souradippatra.SpringBoot_BookStore_GraphQL.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Book;
import souradippatra.SpringBoot_BookStore_GraphQL.repository.BookRepository;

import java.util.List;

@Service
@Transactional
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
    }
}
