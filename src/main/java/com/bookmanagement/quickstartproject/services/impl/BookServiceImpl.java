package com.bookmanagement.quickstartproject.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import com.bookmanagement.quickstartproject.domain.BookEntity;
import com.bookmanagement.quickstartproject.repository.BookRepository;
import com.bookmanagement.quickstartproject.services.BookService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService{

    private BookRepository bookRepository;


    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public BookEntity save(BookEntity bookEntity) {
        return this.bookRepository.save(bookEntity);
    }

    @Override
    public BookEntity create(Long isbn, BookEntity bookEntity) {
        bookEntity.setIsbn(isbn);
        return this.bookRepository.save(bookEntity);
    }

    @Override
    public Optional<BookEntity> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public List<BookEntity> findAll() {
        Iterable<BookEntity> bookEntitys=this.bookRepository.findAll();
        return StreamSupport.stream(
            bookEntitys.spliterator(), 
            false
        ).collect(Collectors.toList());
    }

   

    @Override
    public void delete(Long isbn) {
        this.bookRepository.deleteById(isbn);
    }

    @Override
    public boolean isExists(Long id) {
        return this.bookRepository.existsById(id);
    }

    @Override
    public BookEntity partialUpdate(Long isbn, BookEntity bookEntity) {
        bookEntity.setIsbn(isbn);
        return this.bookRepository.findById(isbn).map(existingBook -> {
            Optional.ofNullable(bookEntity.getTitle()).ifPresent(existingBook::setTitle);
            return this.bookRepository.save(existingBook);
        }).orElseThrow(()->new RuntimeException("Book not found"));
    }

    @Override
    public Page<BookEntity> findAll(Pageable pageable) {
        return this.bookRepository.findAll(pageable);
    }

}
