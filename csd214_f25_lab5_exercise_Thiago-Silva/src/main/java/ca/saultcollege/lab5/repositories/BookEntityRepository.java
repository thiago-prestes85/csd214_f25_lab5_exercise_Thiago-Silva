package ca.saultcollege.lab5.repositories;

import ca.saultcollege.lab5.entities.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookEntityRepository extends JpaRepository<BookEntity, Long> {

    // Derived query example
    List<BookEntity> findByAuthor(String author);
}
