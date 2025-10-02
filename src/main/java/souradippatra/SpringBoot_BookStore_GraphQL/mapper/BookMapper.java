package souradippatra.SpringBoot_BookStore_GraphQL.mapper;

import org.springframework.stereotype.Component;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.*;
import souradippatra.SpringBoot_BookStore_GraphQL.model.*;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BookMapper {

    public BookDTO toDTO(Book book) {
        if (book == null) return null;

        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());

        // map author
        dto.setAuthor(authorToDTO(book.getAuthor()));

        // map categories
        dto.setCategories(book.getCategories() != null
                ? book.getCategories().stream().map(this::categoryToDTO).collect(Collectors.toList())
                : List.of());

        return dto;
    }

    public Book toEntity(BookDTO dto) {
        if (dto == null) return null;

        Book book = new Book();
        book.setId(dto.getId());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor() != null ? toAuthorEntity(dto.getAuthor()) : null);
        if (dto.getCategories() != null)
            book.setCategories(dto.getCategories().stream().map(this::toCategoryEntity).collect(Collectors.toList()));
        return book;
    }

    public AuthorDTO authorToDTO(Author author) {
        if (author == null) return null;
        AuthorDTO dto = new AuthorDTO();
        dto.setId(author.getId());
        dto.setName(author.getName());
        return dto;
    }

    public Author toAuthorEntity(AuthorDTO dto) {
        if (dto == null) return null;
        Author author = new Author();
        author.setId(dto.getId());
        author.setName(dto.getName());
        return author;
    }

    public CategoryDTO categoryToDTO(Category category) {
        if (category == null) return null;
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        return dto;
    }

    public Category toCategoryEntity(CategoryDTO dto) {
        if (dto == null) return null;
        Category category = new Category();
        category.setId(dto.getId());
        category.setName(dto.getName());
        return category;
    }
}
