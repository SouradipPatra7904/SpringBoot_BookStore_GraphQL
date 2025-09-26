package souradippatra.SpringBoot_BookStore_GraphQL.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Book;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthorId(Long authorId);
}
