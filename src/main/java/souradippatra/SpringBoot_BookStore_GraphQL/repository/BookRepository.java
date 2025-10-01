package souradippatra.SpringBoot_BookStore_GraphQL.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Book;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // Custom query method to fetch books by author
    List<Book> findByAuthorId(Long authorId);
}
