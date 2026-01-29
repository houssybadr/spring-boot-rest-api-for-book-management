package com.bookmanagement.quickstartproject.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public interface CrudService<E,ID> {
    E save(E entity);
    Optional<E> findById(ID id);
    List<E> findAll();
    Page<E> findAll(Pageable page);
    void delete(ID id);
    boolean isExists(ID o);
    E partialUpdate(ID id,E entity);
    
}
