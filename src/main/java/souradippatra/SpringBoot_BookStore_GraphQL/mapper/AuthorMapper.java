package souradippatra.SpringBoot_BookStore_GraphQL.mapper;

import org.springframework.stereotype.Component;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.AuthorDTO;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Author;

import java.util.stream.Collectors;

@Component
public class AuthorMapper {
    public AuthorDTO toDTO(Author author) {
        AuthorDTO dto = new AuthorDTO();
        dto.setId(author.getId());
        dto.setName(author.getName());
        dto.setBio(author.getBio());
        dto.setBookIds(author.getBooks().stream().map(b -> b.getId()).collect(Collectors.toList()));
        return dto;
    }
}
