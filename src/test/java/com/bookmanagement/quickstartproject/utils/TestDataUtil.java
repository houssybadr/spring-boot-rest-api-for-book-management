package com.bookmanagement.quickstartproject.utils;

import com.bookmanagement.quickstartproject.domain.AuthorEntity;
import com.bookmanagement.quickstartproject.domain.BookEntity;

public class TestDataUtil {
    public static AuthorEntity createAuthorA(){
        return AuthorEntity.builder()
        .age(30)
        .name("anass")
        .build();
    }

    public static AuthorEntity createAuthorB(){
        return AuthorEntity.builder()
        .age(21)
        .name("badr")
        .build();
    }

    public static AuthorEntity createAuthorC(){
        return AuthorEntity.builder()
        .age(25)
        .name("camille")
        .build();
    }

    public static BookEntity createBookA(AuthorEntity authorEntity){
        return BookEntity.builder()
        .author(authorEntity)
        .isbn(0L)
        .title("testTitleA")
        .build();
    }

    public static BookEntity createBookB(AuthorEntity authorEntity){
        return BookEntity.builder()
        .author(authorEntity)
        .isbn(0L)
        .title("testTitleB")
        .build();
    }

    public static BookEntity createBookC(AuthorEntity authorEntity){
        return BookEntity.builder()
        .author(authorEntity)
        .isbn(0L)
        .title("testTitleC")
        .build();
    }
}
