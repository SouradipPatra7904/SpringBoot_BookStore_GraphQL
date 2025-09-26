package souradippatra.SpringBoot_BookStore_GraphQL.resolver;

import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Book;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Author;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Category;
import souradippatra.SpringBoot_BookStore_GraphQL.repository.BookRepository;
import souradippatra.SpringBoot_BookStore_GraphQL.repository.AuthorRepository;
import souradippatra.SpringBoot_BookStore_GraphQL.repository.CategoryRepository;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class BookResolver {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;

    public BookResolver(BookRepository bookRepository, AuthorRepository authorRepository,
                        CategoryRepository categoryRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
    }

    @QueryMapping
    public List<Book> allBooks() {
        return bookRepository.findAll();
    }

    @MutationMapping
    public Book addBook(String title, String isbn, Long authorId, List<Long> categoryIds, int copies) {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        List<Category> categories = categoryIds.stream()
                .map(id -> categoryRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Category not found")))
                .collect(Collectors.toList());

        Book book = new Book();
        book.setTitle(title);
        book.setIsbn(isbn);
        book.setCopiesAvailable(copies);
        book.setAuthor(author);
        book.setCategories(categories);

        return bookRepository.save(book);
    }
}
