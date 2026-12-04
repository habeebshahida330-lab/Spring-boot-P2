package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.BookDAO;
import com.example.demo.Model.BookEntity;

@Service
public class BookService {

    private final BookDAO dao;

    public BookService(BookDAO dao) {
        this.dao = dao;
    }

    public BookEntity addBook(BookEntity book) {
        return dao.saveBook(book);
    }

    public List<BookEntity> getAllBooks() {
        return dao.getAllBooks();
    }

    public BookEntity getById(int id) {
        return dao.getById(id);
    }

    public void deleteById(int id) {
        dao.deleteById(id);
    }

    public BookEntity updateBook(int id, BookEntity book) {
        return dao.updateBook(id, book);
    }
}