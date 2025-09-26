package souradippatra.SpringBoot_BookStore_GraphQL.mapper;

import org.springframework.stereotype.Component;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.LibraryUserDTO;
import souradippatra.SpringBoot_BookStore_GraphQL.model.LibraryUser;
import java.util.stream.Collectors;

@Component
public class LibraryUserMapper {
    public LibraryUserDTO toDTO(LibraryUser user) {
        LibraryUserDTO dto = new LibraryUserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setBorrowedBookIds(user.getBorrowedBooks().stream().map(b -> b.getId()).collect(Collectors.toList()));
        return dto;
    }
}
