package com.example.demo.book;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookRepository bookRepository;
    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    @PostMapping
        public Book createBook(@RequestBody Book book){
        return bookService.createBook(book);
    }

    @GetMapping
    public List<Book> getBooksByGenre(@RequestParam(required = false) String genre){
     return bookService.getBooksByGenre(genre);
    }




}
