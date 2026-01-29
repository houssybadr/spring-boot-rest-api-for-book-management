package com.bookmanagement.quickstartproject.services;

import com.bookmanagement.quickstartproject.domain.BookEntity;

public interface BookService extends CrudService<BookEntity,Long>{
    BookEntity create(Long isbn, BookEntity bookEntity);

    //boolean isExists(Long o);
}
