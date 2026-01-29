package com.bookmanagement.quickstartproject.mapper.Impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.bookmanagement.quickstartproject.domain.BookEntity;
import com.bookmanagement.quickstartproject.domain.dto.BookDto;
import com.bookmanagement.quickstartproject.mapper.Mapper;

@Component
public class BookMapper implements Mapper<BookEntity,BookDto>{
    private ModelMapper modelMapper;
    
    public BookMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public BookDto mapToDto(BookEntity bookEntity) {
        return this.modelMapper.map(bookEntity,BookDto.class);
    }

    @Override
    public BookEntity mapFromDto(BookDto bookDto) {
        return this.modelMapper.map(bookDto,BookEntity.class);
    }

}
