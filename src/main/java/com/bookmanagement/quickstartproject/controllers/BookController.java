package com.bookmanagement.quickstartproject.controllers;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookmanagement.quickstartproject.domain.BookEntity;
import com.bookmanagement.quickstartproject.domain.dto.AuthorDto;
import com.bookmanagement.quickstartproject.domain.dto.BookDto;
import com.bookmanagement.quickstartproject.mapper.Impl.BookMapper;
import com.bookmanagement.quickstartproject.services.BookService;

@RestController
@RequestMapping(path = "/book")
public class BookController {

    private BookService bookService;

    private BookMapper bookMapper;
    
    public BookController(BookService bookService,BookMapper bookMapper) {
        this.bookService = bookService;
        this.bookMapper = bookMapper;
    }

    @PutMapping(path = "/{isbn}")
    public ResponseEntity<BookDto> createUpdate(
        @PathVariable("isbn") Long isbn,
        @RequestBody BookDto bookDto
    ){
        BookEntity bookEntity = this.bookMapper.mapFromDto(bookDto);
        boolean exists = bookService.isExists(isbn);
        BookEntity savedBookEntity = this.bookService.create(isbn,bookEntity);
        BookDto savedUpdatedBookDto = this.bookMapper.mapToDto(savedBookEntity);

        if (exists) {
            return new ResponseEntity<>(savedUpdatedBookDto, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(savedUpdatedBookDto, HttpStatus.CREATED);
        }
    }

    @GetMapping
    public ResponseEntity<List<BookDto>> findAll(){
        List<BookEntity> fetchedBookEntitys =this.bookService.findAll();
        List<BookDto> fetchedBookDtos=fetchedBookEntitys.stream().map(this.bookMapper::mapToDto).collect(Collectors.toList());
        return new ResponseEntity<>(fetchedBookDtos,HttpStatus.OK);
    }

    @GetMapping(path = {"/{isbn}"})
    public ResponseEntity<BookDto> findById(
        @PathVariable("isbn") Long isbn
    ){
        Optional<BookEntity> foundBook = bookService.findById(isbn);
        return foundBook.map(bookEntity -> {
                BookDto bookDto = this.bookMapper.mapToDto(bookEntity);
                return new ResponseEntity<>(bookDto,HttpStatus.FOUND);  
            }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PatchMapping(path={"/{isbn}"})
    public ResponseEntity<BookDto> partialUpdate(
        @PathVariable Long isbn,
        @RequestBody BookDto bookDto
    ){
        if(!this.bookService.isExists(isbn)) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        BookEntity bookEntity=this.bookMapper.mapFromDto(bookDto);
        BookEntity updatedBookEntity=this.bookService.partialUpdate(isbn, bookEntity);
        BookDto updatedbookDto=this.bookMapper.mapToDto(updatedBookEntity);
        return new ResponseEntity<>(updatedbookDto,HttpStatus.OK);
    }

    @DeleteMapping(path = "/{isbn}")
    public ResponseEntity<AuthorDto> delete(
        @PathVariable("isbn") Long isbn
    ){
        this.bookService.delete(isbn);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/paged")
    public Page<BookDto> findAll(Pageable pageable){
        Page<BookEntity> bookEntityPage=this.bookService.findAll(pageable);
        Page<BookDto> bookDtoPage=bookEntityPage.map(this.bookMapper::mapToDto);
        return bookDtoPage;
    }
}
