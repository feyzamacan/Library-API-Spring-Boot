package com.example.demo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookDAO extends JpaRepository<Book, Long>{
    List<Book> findByAuthorIgnoreCase(String author);
    List<Book> findByGenreIgnoreCase(String genre);
    List<Book> findByAuthorIgnoreCaseAndGenreIgnoreCase(String author, String genre);
}
