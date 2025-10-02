package souradippatra.SpringBoot_BookStore_GraphQL.input;

import java.util.List;

public class BookInput {
    private String title;
    private Long authorId;
    private List<Long> categoryIds;

    // getters & setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }

    public List<Long> getCategoryIds() { return categoryIds; }
    public void setCategoryIds(List<Long> categoryIds) { this.categoryIds = categoryIds; }
}
