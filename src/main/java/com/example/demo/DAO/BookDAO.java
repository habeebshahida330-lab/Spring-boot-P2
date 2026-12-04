package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.DAO.BookDAO;
import com.example.demo.Model.BookEntity;
import com.example.demo.Repository.BookRepository;

@Component 
public class BookDAO {
    private final BookRepository repository;

    public BookDAO(BookRepository repository){
        this.repository=repository;
    }
    //Add book
    public BookEntity saveBook(BookEntity book){
        return repository.save(book);
    }
    //Get All book
    public List<BookEntity> getAllBooks(){
        return repository.findAll();
    }

    //Get book by Id
    public BookEntity getById(int id){
        return repository.findById(id).orElseThrow();

    }
    //delete Book
    public void deleteById(int id){
         repository.deleteById(id);
    }
    //update book
    public BookEntity updateBook(int id,BookEntity book){
        BookEntity oldData=repository.findById(id).orElseThrow();
        oldData.setBookTitle(book.getBookTitle());
        oldData.setAuthorName(book.getAuthorName());
        oldData.setCategory(book.getCategory());
        oldData.setCategory(book.getCategory());
        oldData.setPublisher(book.getPublisher());
        oldData.setPrice(book.getPrice());
        oldData.setTotalCopies(book.getTotalCopies());
        oldData.setAvailableCopies(book.getAvailableCopies());

        return repository.save(oldData);




    }
    


    
}
