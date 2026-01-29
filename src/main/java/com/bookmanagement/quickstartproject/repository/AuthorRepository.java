package com.bookmanagement.quickstartproject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.bookmanagement.quickstartproject.domain.AuthorEntity;

@Repository
public interface AuthorRepository extends CrudRepository<AuthorEntity,Long>,
    PagingAndSortingRepository<AuthorEntity,Long>{

}
