package com.example.BookApp.Repository;

import com.example.BookApp.Entity.Book;
import org.aspectj.apache.bcel.util.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepo extends JpaRepository<Book, Integer> {

    Book findBookByTitle(String title);

    Book findByTitle(String title);
}
