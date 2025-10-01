package souradippatra.SpringBoot_BookStore_GraphQL.resolver;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.*;

import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.*;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Author;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Book;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Category;
import souradippatra.SpringBoot_BookStore_GraphQL.model.LibraryUser;
import souradippatra.SpringBoot_BookStore_GraphQL.service.*;

@Controller
@RequiredArgsConstructor
public class MutationResolver {

    private final BookService bookService;
    private final AuthorService authorService;
    private final CategoryService categoryService;
    private final LibraryUserService libraryUserService;

    @MutationMapping
    public AuthorDTO createAuthor(Author input) {
        return authorService.createAuthor(input.getName());
    }

    @MutationMapping
    public BookDTO createBook(Book input) {
            // Transform List<Category> -> List<Long> in-line
    List<Long> categoryIds = input.getCategories() != null
            ? input.getCategories().stream()
                   .map(Category::getId) //Category instead of CategoryDTO as input.getCategories() returns Book model object field (id)
                   .toList()
            : List.of();
        return bookService.createBook(input.getTitle(), input.getAuthor().getId(), categoryIds);
    }

    @MutationMapping
    public CategoryDTO createCategory(Category input) {
        return categoryService.createCategory(input.getName());
    }

    @MutationMapping
    public LibraryUserDTO createUser(LibraryUser input) {
        return libraryUserService.createUser(input.getName(), input.getEmail());
    }
}
