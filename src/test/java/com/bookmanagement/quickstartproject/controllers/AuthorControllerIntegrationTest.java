package com.bookmanagement.quickstartproject.controllers;

import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.bookmanagement.quickstartproject.domain.AuthorEntity;
import com.bookmanagement.quickstartproject.domain.dto.AuthorDto;
import com.bookmanagement.quickstartproject.mapper.Impl.AuthorMapper;
import com.bookmanagement.quickstartproject.services.AuthorService;
import com.bookmanagement.quickstartproject.utils.TestDataUtil;

import org.junit.jupiter.api.Test;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode=DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@AutoConfigureMockMvc
public class AuthorControllerIntegrationTest {

    @Autowired
    private AuthorService authorService;

    @Autowired
    private ObjectMapper objectmapper; 
    
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AuthorMapper authorMapper;

    @Test
    public void testIfAuthorCreatedReturn201Status() throws Exception{
        AuthorDto authorDto = authorMapper.mapToDto(TestDataUtil.createAuthorA());
        authorDto.setId(null);
        String authorString = objectmapper.writeValueAsString(authorDto);
        mockMvc.perform(
            MockMvcRequestBuilders.post("/author")
            .contentType(MediaType.APPLICATION_JSON)
            .content(authorString)
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.id").isNumber()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.name").value(authorDto.getName())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.age").value(authorDto.getAge())
        );
    }

    @Test
    public void testIfCanGetAllAuthorsReturn200Status() throws Exception{
        AuthorEntity authorEntity = TestDataUtil.createAuthorA();
        this.authorService.save(authorEntity);
        this.mockMvc.perform(
            MockMvcRequestBuilders.get("/author")
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$[0].name").value(authorEntity.getName())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$[0].age").value(authorEntity.getAge())
        );
    }

    @Test
    public void testIfAuthorCanGetById() throws Exception{
        AuthorEntity savedAuthorEntity = this.authorService.save(TestDataUtil.createAuthorB());
        this.mockMvc.perform(
            MockMvcRequestBuilders.get("/author/"+savedAuthorEntity.getId())
        ).andExpect(
            MockMvcResultMatchers.status().isFound()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.id").value(savedAuthorEntity.getId())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.name").value(savedAuthorEntity.getName())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.age").value(savedAuthorEntity.getAge())
        );
    }

    @Test
    public void testIfAuthorCanFullUpdate() throws Exception{
        AuthorEntity authorEntityA = TestDataUtil.createAuthorA();
        AuthorEntity authorEntityB=TestDataUtil.createAuthorB();
        AuthorEntity createdAuthor=this.authorService.save(authorEntityA);
        authorEntityB.setId(createdAuthor.getId());
        String createdAuthorString = this.objectmapper.writeValueAsString(
            this.authorMapper.mapToDto(authorEntityB)
        );
        this.mockMvc.perform(
            MockMvcRequestBuilders.put("/author/"+authorEntityB.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(createdAuthorString)
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.id").value(authorEntityB.getId())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.name").value(authorEntityB.getName())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.age").value(authorEntityB.getAge())
        );
    }

    @Test
    public void testIfAuthorCanPartialUpdate() throws Exception{
        AuthorEntity authorEntityA = TestDataUtil.createAuthorA();
        AuthorEntity authorEntityB=TestDataUtil.createAuthorB();
        AuthorEntity createdAuthor=this.authorService.save(authorEntityA);
        authorEntityB.setId(createdAuthor.getId());
        authorEntityB.setName(createdAuthor.getName());
        String createdAuthorString = this.objectmapper.writeValueAsString(
            this.authorMapper.mapToDto(authorEntityB)
        );
        this.mockMvc.perform(
            MockMvcRequestBuilders.patch("/author/"+authorEntityB.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(createdAuthorString)
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.id").value(authorEntityB.getId())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.name").value(authorEntityA.getName())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.age").value(authorEntityB.getAge())
        );
    }

    @Test
    public void testIfAuthorCanGetDeletedById() throws Exception{
        AuthorEntity savedAuthorEntity = this.authorService.save(TestDataUtil.createAuthorB());
        this.mockMvc.perform(
            MockMvcRequestBuilders.delete("/author/"+savedAuthorEntity.getId())
        ).andExpect(
            MockMvcResultMatchers.status().isNoContent()
        );
    }
}
