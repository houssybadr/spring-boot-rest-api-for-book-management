package com.bookmanagement.quickstartproject.mapper.Impl;



import com.bookmanagement.quickstartproject.domain.AuthorEntity;
import com.bookmanagement.quickstartproject.domain.dto.AuthorDto;
import com.bookmanagement.quickstartproject.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class AuthorMapper implements Mapper<AuthorEntity,AuthorDto>{

    private ModelMapper modelMapper;

    public AuthorMapper(ModelMapper modelMapper){
        this.modelMapper=modelMapper;
    }

    @Override
    public AuthorDto mapToDto(AuthorEntity authorEtity){
        return modelMapper.map(authorEtity,AuthorDto.class);
    }

    @Override
    public AuthorEntity mapFromDto(AuthorDto authorDto){
        return modelMapper.map(authorDto,AuthorEntity.class);
    }
}
