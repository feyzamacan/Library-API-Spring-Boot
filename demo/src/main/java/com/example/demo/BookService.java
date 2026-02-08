package com.example.demo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookDAO dao;

    //inject dao PRIVATE FINAL!
    //inject dao constructo
    public BookService(BookDAO dao){
        this.dao = dao;
    }

    //post
    //create a book
    //dto parameter
    //book book new book with dto parameters
    //return save book with dao
    //@PostMapping //correct?
    public Book createBook(BookDTO dto){
        Book book = new Book(
                dto.title(),
                dto.author(),
                dto.genre(),
                dto.pages(),
                dto.publishedYear()
        );
        return dao.save(book);
    }

    //get
    //find all books
    //filter if else
    //return all books
    //@GetMapping
    public List<Book> getAllBooks(String author, String genre){
        if(author != null && genre != null){
            return dao.findByAuthorIgnoreCaseAndGenreIgnoreCase(author, genre);
        }
        else if(author != null){
            return dao.findByAuthorIgnoreCase(author);
        }
        else if(genre != null){
            return dao.findByGenreIgnoreCase(genre);
        }
        return dao.findAll();
    }

    //get
    //find one book
    //return find by id or else null
    public Book getBookById(Long id){
        return dao.findById(id).orElse(null);
    }



}
