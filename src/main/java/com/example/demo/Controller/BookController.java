package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.BookEntity;
import com.example.demo.Service.BookService;



@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    // Hello
    @GetMapping("/hello")
    public String name() {
        return "Hello Shahida - Library Management System";
    }

    // Add student
    @PostMapping
    public BookEntity addStudent(@RequestBody BookEntity book) {
        return service.addBook(book);
    }

    // Get all students
    @GetMapping
    public List<BookEntity> getBooks() {
        return service.getAllBooks();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public BookEntity getById(@PathVariable int id) {
        return service.getById(id);
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable int id) {
        service.deleteById(id);
        return "Book deleted successfully";
    }

    // Update student
    @PutMapping("/{id}")
    public BookEntity updateBook(
            @PathVariable int id,
            @RequestBody BookEntity book) {
        return service.updateBook(id , book);
    }

   

    
}
