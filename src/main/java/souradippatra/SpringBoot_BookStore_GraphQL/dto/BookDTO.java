package souradippatra.SpringBoot_BookStore_GraphQL.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class BookDTO {
    private Long id;
    private String title;
    private String isbn;
    private LocalDate publishedDate;
    private int copiesAvailable;
    private Long authorId;
    private List<Long> categoryIds;
    private AuthorDTO author;              // full author info
    private List<CategoryDTO> categories;  // full categories
    
    public BookDTO(Long id, String title, String isbn, LocalDate publishedDate, int copiesAvailable, Long authorId,
            List<Long> categoryIds) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.publishedDate = publishedDate;
        this.copiesAvailable = copiesAvailable;
        this.authorId = authorId;
        this.categoryIds = categoryIds;
    }
    public BookDTO(){}
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public LocalDate getPublishedDate() {
        return publishedDate;
    }
    public void setPublishedDate(LocalDate publishedDate) {
        this.publishedDate = publishedDate;
    }
    public int getCopiesAvailable() {
        return copiesAvailable;
    }
    public void setCopiesAvailable(int copiesAvailable) {
        this.copiesAvailable = copiesAvailable;
    }
    public Long getAuthorId() {
        return authorId;
    }
    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }
    public List<Long> getCategoryIds() {
        return categoryIds;
    }
    public void setCategoryIds(List<Long> categoryIds) {
        this.categoryIds = categoryIds;
    }

}
