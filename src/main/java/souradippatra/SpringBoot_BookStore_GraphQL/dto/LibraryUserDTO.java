package souradippatra.SpringBoot_BookStore_GraphQL.dto;

import java.util.List;

public class LibraryUserDTO {
    private Long id;
    private String name;
    private String email;
    private List<Long> borrowedBookIds;

    public LibraryUserDTO(){}

    
    public LibraryUserDTO(Long id, String name, String email, List<Long> borrowedBookIds) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.borrowedBookIds = borrowedBookIds;
    }

    // getters and setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public List<Long> getBorrowedBookIds() {
        return borrowedBookIds;
    }
    public void setBorrowedBookIds(List<Long> borrowedBookIds) {
        this.borrowedBookIds = borrowedBookIds;
    }
    
}
