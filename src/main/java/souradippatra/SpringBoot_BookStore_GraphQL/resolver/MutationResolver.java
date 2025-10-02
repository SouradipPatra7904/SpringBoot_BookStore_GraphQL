package souradippatra.SpringBoot_BookStore_GraphQL.resolver;

import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.*;
import souradippatra.SpringBoot_BookStore_GraphQL.input.*;
import souradippatra.SpringBoot_BookStore_GraphQL.service.*;

@Controller
@RequiredArgsConstructor
public class MutationResolver {

    private final AuthorService authorService;
    private final BookService bookService;
    private final CategoryService categoryService;
    private final LibraryUserService libraryUserService;

    @MutationMapping
    public AuthorDTO createAuthor(@Argument AuthorInput input) {
        return authorService.createAuthor(input.getName());
    }

    @MutationMapping
    public BookDTO createBook(@Argument BookInput input) {
        return bookService.createBook(input.getTitle(), input.getAuthorId(), input.getCategoryIds());
    }

    @MutationMapping
    public CategoryDTO createCategory(@Argument CategoryInput input) {
        return categoryService.createCategory(input.getName());
    }

    @MutationMapping
    public LibraryUserDTO createUser(@Argument LibraryUserInput input) {
        return libraryUserService.createUser(input.getName(), input.getEmail());
    }
}
