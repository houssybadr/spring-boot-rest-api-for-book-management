package com.bookmanagement.quickstartproject.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.bookmanagement.quickstartproject.domain.AuthorEntity;
import com.bookmanagement.quickstartproject.repository.AuthorRepository;
import com.bookmanagement.quickstartproject.services.AuthorService;

@Service
public class AuthorServiceImpl implements AuthorService{

    private AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository){
        this.authorRepository=authorRepository;
    }

    @Override
    public AuthorEntity save(AuthorEntity entity) {
        return authorRepository.save(entity);
    }

    @Override
    public Optional<AuthorEntity> findById(Long id) {
        return authorRepository.findById(id);
    }

    @Override
    public List<AuthorEntity> findAll() {
        Iterable<AuthorEntity> authors = authorRepository.findAll();
        return StreamSupport.stream(authors.spliterator(), false).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        this.authorRepository.deleteById(id);
    }

    @Override
    public boolean isExists(Long id) {
        return this.authorRepository.existsById(id);
    }

    @Override
    public AuthorEntity partialUpdate(Long id, AuthorEntity authorEntity) {
        authorEntity.setId(id);
        return this.authorRepository.findById(id)
            .map(existingAuthor -> {
                Optional.ofNullable(authorEntity.getAge()).ifPresent(existingAuthor::setAge);
                Optional.ofNullable(authorEntity.getName()).ifPresent(existingAuthor::setName);
                return this.authorRepository.save(existingAuthor);
            }).orElseThrow(()->new RuntimeException("Author not found"));
    }

    @Override
    public Page<AuthorEntity> findAll(Pageable pageable) {
        return this.authorRepository.findAll(pageable);
    }   

}
