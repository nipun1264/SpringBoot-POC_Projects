package com.example.BookApp.Service;

import com.example.BookApp.Entity.Book;
import com.example.BookApp.Repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class BookService {

    @Autowired
    BookRepo bookRepo;

    public Book addBook(Book book) {
        return bookRepo.save(book);
    }



    public Book getByName(String bookName) {
       Book book= bookRepo.findByTitle(bookName);
       return book;

    }

    public Book setAuthor(Book bookByName, String authName) {
        bookByName.setAuthor(authName);
        return bookByName;
    }

    public void deleteById(Integer id) {
       bookRepo.deleteById(id);
    }
}
