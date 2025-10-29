package org.com.bookstoreapi.repository;

import org.com.bookstoreapi.model.db.BookData;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookDataRepo extends CrudRepository<BookData, Long> {

    List<BookData> findByAuthor(String author, Pageable pageable);
}
