package com.example.demo;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.BookService;
import com.example.demo.BookDTO;
import com.example.demo.Book;


import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.awt.image.ReplicateScaleFilter;
import java.util.List;

@RestController
@RequestMapping("/books")

public class BookController{
    //inject service
    private final BookService service;
    public BookController(BookService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody BookDTO dto){
        Book book = service.createBook(dto);
        return new ResponseEntity<>(book, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks(
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String genre
    )
    {
        return ResponseEntity.ok(service.getAllBooks(author, genre));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id)
{
    Book book = service.getBookById(id);
    if(book == null){
        return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(book);
}
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateBook(){
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
}
    @PatchMapping("/{id}")
    public ResponseEntity<Void> patchBook(){
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(){
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
    }


}

















