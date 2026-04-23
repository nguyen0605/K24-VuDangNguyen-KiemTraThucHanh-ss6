package com.re.bookstore.kiemtrathuchanh_ss6.controller;

import com.re.bookstore.kiemtrathuchanh_ss6.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class BookController {
    private static final List<Book> BOOKS = List.of(
            new Book(1, "Clean Code", "Robert C. Martin", 280000),
            new Book(2, "Effective Java", "Joshua Bloch", 350000),
            new Book(3, "Spring in Action", "Craig Walls", 420000),
            new Book(4, "Head First Design Patterns", "Eric Freeman", 295000),
            new Book(5, "Java Concurrency in Practice", "Brian Goetz", 390000)
    );

    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", BOOKS);
        return "books/list";
    }

    @GetMapping("/books/{id}")
    public String bookDetail(@PathVariable("id") int id, Model model) {
        Book book = BOOKS.stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElse(null);

        if (book == null) {
            return "redirect:/books";
        }

        model.addAttribute("book", book);
        return "books/detail";
    }
}
