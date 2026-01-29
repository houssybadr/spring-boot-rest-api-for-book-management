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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookmanagement.quickstartproject.domain.AuthorEntity;
import com.bookmanagement.quickstartproject.domain.dto.AuthorDto;
import com.bookmanagement.quickstartproject.mapper.Impl.AuthorMapper;
import com.bookmanagement.quickstartproject.services.AuthorService;

@RestController
@RequestMapping(path="/author")
public class AuthorController {

    private AuthorService authorService;
    private AuthorMapper authorMapper;

    public AuthorController(AuthorService authorService,AuthorMapper authorMapper){
        this.authorService=authorService;
        this.authorMapper=authorMapper;
    }

    @PostMapping
    public ResponseEntity<AuthorDto> create(@RequestBody AuthorDto authorDto){
        AuthorEntity authorEntity = this.authorMapper.mapFromDto(authorDto);
        authorEntity.setId(null);
        AuthorEntity savedAuthorEntity = this.authorService.save(authorEntity);
        return new ResponseEntity<>(this.authorMapper.mapToDto(savedAuthorEntity),HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AuthorDto>> findAll(){
        List<AuthorEntity> fetchedAuthorEntitys=authorService.findAll();
        List<AuthorDto> fetchedAuthorDtos=fetchedAuthorEntitys.stream().map(this.authorMapper::mapToDto).collect(Collectors.toList());
        return new ResponseEntity<>(fetchedAuthorDtos,HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<AuthorDto> findById(
        @PathVariable("id") Long id
    ){
        Optional<AuthorEntity> foundAuthor=this.authorService.findById(id);
        return foundAuthor.map(authorEntity ->{
            AuthorDto authorDto= this.authorMapper.mapToDto(authorEntity);
            return new ResponseEntity<>(authorDto,HttpStatus.FOUND);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(path="/{id}")
    public ResponseEntity<AuthorDto> fullUpdate(
        @PathVariable("id") Long id,
        @RequestBody AuthorDto authorDto
    ){
        
        if (!this.authorService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        authorDto.setId(id);
        AuthorEntity autorEntity=this.authorMapper.mapFromDto(authorDto);
        AuthorEntity updatedAutorEntity = this.authorService.save(autorEntity);
        AuthorDto updatedAuthorDto=this.authorMapper.mapToDto(updatedAutorEntity);
        return new ResponseEntity<>(updatedAuthorDto,HttpStatus.OK);
    }

    @PatchMapping(path="/{id}")
    public ResponseEntity<AuthorDto> partialUpdate(
        @PathVariable("id") Long id,
        @RequestBody AuthorDto authorDto
    ){
        if(!authorService.isExists(id)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        AuthorEntity autorEntity=this.authorMapper.mapFromDto(authorDto);
        AuthorEntity updatedAuthorEntity= this.authorService.partialUpdate(id, autorEntity);
        AuthorDto updatedAuthorDto=this.authorMapper.mapToDto(updatedAuthorEntity);
        return new ResponseEntity<>(updatedAuthorDto,HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<AuthorDto> delete(
        @PathVariable("id") Long id
    ){
        this.authorService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/paged")
    public Page<AuthorDto> findAll(Pageable pageable){
        Page<AuthorEntity> authorEntityPage =this.authorService.findAll(pageable);
        Page<AuthorDto> authorDtoPage =authorEntityPage.map(this.authorMapper::mapToDto);
        return authorDtoPage;
    }
}
