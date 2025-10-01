package souradippatra.SpringBoot_BookStore_GraphQL.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.LibraryUserDTO;
import souradippatra.SpringBoot_BookStore_GraphQL.exception.ResourceNotFoundException;
import souradippatra.SpringBoot_BookStore_GraphQL.mapper.LibraryUserMapper;
import souradippatra.SpringBoot_BookStore_GraphQL.model.LibraryUser;
import souradippatra.SpringBoot_BookStore_GraphQL.repository.LibraryUserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LibraryUserService {

    private final LibraryUserRepository libraryUserRepository;
    private final LibraryUserMapper libraryUserMapper;

    public List<LibraryUserDTO> getAllUsers() {
        return libraryUserRepository.findAll()
                .stream()
                .map(libraryUserMapper::toDTO)
                .collect(Collectors.toList());
    }

    public LibraryUserDTO getUserById(Long id) {
        LibraryUser user = libraryUserRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
        return libraryUserMapper.toDTO(user);
    }

    public LibraryUserDTO createUser(String name, String email) {
        if (libraryUserRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("User already exists with email: " + email);
        }
        LibraryUser user = new LibraryUser();
        user.setName(name);
        user.setEmail(email);
        return libraryUserMapper.toDTO(libraryUserRepository.save(user));
    }
}
