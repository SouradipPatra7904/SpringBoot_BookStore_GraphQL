package souradippatra.SpringBoot_BookStore_GraphQL.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.BookDTO;
import souradippatra.SpringBoot_BookStore_GraphQL.exception.ResourceNotFoundException;
import souradippatra.SpringBoot_BookStore_GraphQL.mapper.BookMapper;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Author;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Book;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Category;
import souradippatra.SpringBoot_BookStore_GraphQL.repository.AuthorRepository;
import souradippatra.SpringBoot_BookStore_GraphQL.repository.BookRepository;
import souradippatra.SpringBoot_BookStore_GraphQL.repository.CategoryRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;
    private final CategoryRepository categoryRepository;

    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(bookMapper::toDTO)
                .collect(Collectors.toList());
    }

    public BookDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));
        return bookMapper.toDTO(book);
    }

public BookDTO createBook(String title, Long authorId, List<Long> categoryIds) {
    // fetch author
    Author author = authorRepository.findById(authorId)
            .orElseThrow(() -> new ResourceNotFoundException("Author not found with id " + authorId));

    // fetch categories
    List<Category> categories = categoryIds != null
            ? categoryIds.stream()
                .map(id -> categoryRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + id)))
                .toList()
            : List.of();

    // create book entity
    Book book = new Book();
    book.setTitle(title);
    book.setAuthor(author);
    book.setCategories(categories.isEmpty() ? null : List.copyOf(categories));

    // save
    Book savedBook = bookRepository.save(book);

    // map to DTO
    return bookMapper.toDTO(savedBook); // includes author & categories now
}



}
