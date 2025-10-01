package souradippatra.SpringBoot_BookStore_GraphQL.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    // Extra queries if needed, e.g. findByName
    boolean existsByName(String name);
}
