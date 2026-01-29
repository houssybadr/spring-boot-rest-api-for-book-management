package com.bookmanagement.quickstartproject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.bookmanagement.quickstartproject.domain.BookEntity;

@Repository
public interface BookRepository extends CrudRepository<BookEntity,Long>,
    PagingAndSortingRepository<BookEntity,Long>{

}
