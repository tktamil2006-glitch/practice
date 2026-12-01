package com.example.Welcome.API.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class BookController {

    @GetMapping("/books")
    public String books() {
        return "Display all books";
    }

    @GetMapping("/books/{id}")
    public int bookById(@PathVariable int id) {
        return id;
    }

    @GetMapping("/books/search")
    public String search(@RequestParam String author) {
        return "Book Author: " + author;
    }

    @PostMapping("/books")
    public String add() {
        return "Book added successfully";
    }

    @PutMapping("/books/{id}")
    public String update(@PathVariable int id) {
        return "Book updated: " + id;
    }

    @DeleteMapping("/books/{id}")
    public String delete(@PathVariable int id) {
        return "Book deleted: " + id;
    }
}