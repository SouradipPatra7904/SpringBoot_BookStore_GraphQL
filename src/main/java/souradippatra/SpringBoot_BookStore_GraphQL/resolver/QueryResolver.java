package souradippatra.SpringBoot_BookStore_GraphQL.resolver;

import lombok.RequiredArgsConstructor;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.*;
import souradippatra.SpringBoot_BookStore_GraphQL.service.*;

import java.util.List;

@Component
@Controller
@RequiredArgsConstructor
public class QueryResolver {

    private final BookService bookService;
    private final AuthorService authorService;
    private final CategoryService categoryService;
    private final LibraryUserService libraryUserService;

    // Books
    @QueryMapping
    public List<BookDTO> allBooks() { return bookService.getAllBooks(); }

    @QueryMapping
    public BookDTO bookById(@Argument Long id) { return bookService.getBookById(id); }

    // Authors
    @QueryMapping
    public List<AuthorDTO> allAuthors() { return authorService.getAllAuthors(); }

    @QueryMapping
    public AuthorDTO authorById(@Argument Long id) { return authorService.getAuthorById(id); }

    // Categories
    @QueryMapping
    public List<CategoryDTO> allCategories() { return categoryService.getAllCategories(); }

    @QueryMapping
    public CategoryDTO categoryById(@Argument Long id) { return categoryService.getCategoryById(id); }

    // Users
    @QueryMapping
    public List<LibraryUserDTO> allUsers() { return libraryUserService.getAllUsers(); }

    @QueryMapping
    public LibraryUserDTO userById(@Argument Long id) { return libraryUserService.getUserById(id); }
}
