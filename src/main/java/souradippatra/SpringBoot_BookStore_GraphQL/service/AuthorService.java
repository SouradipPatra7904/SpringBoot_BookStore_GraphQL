package souradippatra.SpringBoot_BookStore_GraphQL.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.AuthorDTO;
import souradippatra.SpringBoot_BookStore_GraphQL.exception.ResourceNotFoundException;
import souradippatra.SpringBoot_BookStore_GraphQL.mapper.AuthorMapper;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Author;
import souradippatra.SpringBoot_BookStore_GraphQL.repository.AuthorRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    public List<AuthorDTO> getAllAuthors() {
        return authorRepository.findAll()
                .stream()
                .map(authorMapper::toDTO)
                .collect(Collectors.toList());
    }

    public AuthorDTO getAuthorById(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id " + id));
        return authorMapper.toDTO(author);
    }

    public AuthorDTO createAuthor(String name) {
        if (authorRepository.existsByName(name)) {
            throw new IllegalArgumentException("Author already exists with name: " + name);
        }
        Author author = new Author();
        author.setName(name);
        return authorMapper.toDTO(authorRepository.save(author));
    }
}
