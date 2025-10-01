package souradippatra.SpringBoot_BookStore_GraphQL.mapper;

import souradippatra.SpringBoot_BookStore_GraphQL.model.Book;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Category;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.BookDTO;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookMapper {
    public BookDTO toDTO(Book book) {
        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setIsbn(book.getIsbn());
        dto.setPublishedDate(book.getPublishedDate());
        dto.setCopiesAvailable(book.getCopiesAvailable());
        dto.setAuthorId(book.getAuthor().getId());
        dto.setCategoryIds(
            book.getCategories() != null
                ? book.getCategories().stream().map(Category::getId).toList()
                : List.of()
        );        
        return dto;
    }

    public Book toEntity(BookDTO dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setIsbn(dto.getIsbn());
        book.setPublishedDate(dto.getPublishedDate());
        book.setCopiesAvailable(dto.getCopiesAvailable());
        // author & categories set in service
        return book;
    }
}
