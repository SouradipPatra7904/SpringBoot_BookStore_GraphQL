package souradippatra.SpringBoot_BookStore_GraphQL.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import souradippatra.SpringBoot_BookStore_GraphQL.model.LibraryUser;

import java.util.Optional;

@Repository
public interface LibraryUserRepository extends JpaRepository<LibraryUser, Long> {
    Optional<LibraryUser> findByEmail(String email);
    boolean existsByEmail(String email);
}
