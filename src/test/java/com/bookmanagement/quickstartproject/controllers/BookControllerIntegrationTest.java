package com.bookmanagement.quickstartproject.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.bookmanagement.quickstartproject.domain.BookEntity;
import com.bookmanagement.quickstartproject.domain.dto.BookDto;
import com.bookmanagement.quickstartproject.mapper.Impl.BookMapper;
import com.bookmanagement.quickstartproject.services.BookService;
import com.bookmanagement.quickstartproject.utils.TestDataUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BookControllerIntegrationTest {

    @Autowired
    private BookService bookService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private BookMapper bookMapper;

    @Test
    public void testIfBookGetCreatedReturnCreatedStatus() throws Exception{
        BookDto bookDto = this.bookMapper.mapToDto(TestDataUtil.createBookA(null));
        String bookString=objectMapper.writeValueAsString(bookDto);
        this.mockMvc.perform(
            MockMvcRequestBuilders.put("/book/" + bookDto.getIsbn())
                .contentType(MediaType.APPLICATION_JSON)
                .content(bookString)
        ).andExpect(
            MockMvcResultMatchers.status().isCreated()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.title").value(bookDto.getTitle())
        ).andExpect(
           MockMvcResultMatchers.jsonPath("$.isbn").value(bookDto.getIsbn()) 
        );
    }

    @Test
    public void testIfCanGetAllBooks() throws Exception{
        BookEntity booEntity = TestDataUtil.createBookA(null);
        this.bookService.save(booEntity);
        this.mockMvc.perform(
            MockMvcRequestBuilders.get("/book")
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$[0].isbn").value(booEntity.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$[0].title").value(booEntity.getTitle())
        );
    }

    @Test
    public void testIfAuthorCanGetById() throws Exception{
        BookEntity createdBook=TestDataUtil.createBookA(null);
        BookEntity savedBookEntity = this.bookService.create(createdBook.getIsbn(),createdBook);
        this.mockMvc.perform(
            MockMvcRequestBuilders.get("/book/"+savedBookEntity.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.status().isFound()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.isbn").value(savedBookEntity.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.title").value(savedBookEntity.getTitle())
        );
    }

    @Test
    public void testIfAuthorCanFullUpdate() throws Exception{
        BookEntity bookEntityA = TestDataUtil.createBookA(null);
        BookEntity bookEntityB=TestDataUtil.createBookB(null);
        BookEntity createdBook=this.bookService.save(bookEntityA);
        bookEntityB.setIsbn(createdBook.getIsbn());
        String createdBookString = this.objectMapper.writeValueAsString(
            this.bookMapper.mapToDto(bookEntityB)
        );
        this.mockMvc.perform(
            MockMvcRequestBuilders.put("/book/"+bookEntityB.getIsbn())
                .contentType(MediaType.APPLICATION_JSON)
                .content(createdBookString)
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.isbn").value(bookEntityB.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.title").value(bookEntityB.getTitle())
        );
    }

    @Test
    public void testIfAuthorCanPartialUpdate() throws Exception{
        BookEntity bookEntityA = TestDataUtil.createBookA(null);
        BookEntity bookEntityB=TestDataUtil.createBookB(null);
        BookEntity createdBook=this.bookService.save(bookEntityA);
        bookEntityB.setIsbn(createdBook.getIsbn());
        String createdBookString = this.objectMapper.writeValueAsString(
            this.bookMapper.mapToDto(bookEntityB)
        );
        this.mockMvc.perform(
            MockMvcRequestBuilders.patch("/book/"+bookEntityB.getIsbn())
                .contentType(MediaType.APPLICATION_JSON)
                .content(createdBookString)
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.isbn").value(bookEntityB.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.title").value(bookEntityB.getTitle())
        );
    }

    @Test
    public void testIfAuthorCanGetDeletedById() throws Exception{
        BookEntity createdBook=TestDataUtil.createBookA(null);
        BookEntity savedBookEntity = this.bookService.create(createdBook.getIsbn(),createdBook);
        this.mockMvc.perform(
            MockMvcRequestBuilders.delete("/book/"+savedBookEntity.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.status().isNoContent()
        );
    }

}
