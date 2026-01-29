package com.bookmanagement.quickstartproject.mapper;

public interface Mapper <E,D>{
    D mapToDto(E entity);
    E mapFromDto(D dto);
}
