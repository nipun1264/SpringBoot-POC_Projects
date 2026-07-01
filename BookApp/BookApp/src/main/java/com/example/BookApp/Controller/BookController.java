package com.example.BookApp.Controller;

import com.example.BookApp.Entity.Book;
import com.example.BookApp.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book/v1")
public class BookController {

    BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book savedBook = bookService.addBook(book);
        return ResponseEntity.ok(savedBook);
    }
    @GetMapping("/getBook/{bookName}")
    public ResponseEntity<Book> getBookByName(@PathVariable String bookName) {
        Book bookByName =bookService.getByName(bookName);
        return ResponseEntity.ok(bookByName);

    }

    @PutMapping("/updateBook/{AuthName}/{bookName}")
    public ResponseEntity<Book> updateBookAuthor(@PathVariable String AuthName, @PathVariable String bookName) {
        Book bookByName =bookService.getByName(bookName);

        Book book = bookService.setAuthor(bookByName, AuthName);
        return ResponseEntity.ok(book);
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Book> deleteBook(@PathVariable Integer id) {
        bookService.deleteById(id);
        return ResponseEntity.ok().build();
    }




    @GetMapping("/hello")
    public String hello(){
        System.out.println("Hello World");
        return "Hello World";
    }
}
