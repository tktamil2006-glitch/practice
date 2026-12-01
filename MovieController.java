package com.example.Welcome.API.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class MovieController {

    @GetMapping("/movies")
    public String movies() {
        return "Display all movies";
    }

    @GetMapping("/movies/{id}")
    public int movieById(@PathVariable int id) {
        return id;
    }

    @GetMapping("/movies/search")
    public String search(@RequestParam String genre) {
        return "Movie Genre: " + genre;
    }

    @PostMapping("/movies")
    public String add() {
        return "Movie added successfully";
    }

    @PutMapping("/movies/{id}")
    public String update(@PathVariable int id) {
        return "Movie details updated: " + id;
    }

    @DeleteMapping("/movies/{id}")
    public String delete(@PathVariable int id) {
        return "Movie deleted: " + id;
    }
}