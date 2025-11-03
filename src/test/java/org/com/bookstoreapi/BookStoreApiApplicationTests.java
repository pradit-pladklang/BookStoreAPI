package org.com.bookstoreapi;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.com.bookstoreapi.model.dto.BookDataDTO;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class BookStoreApiApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void contextLoads() {
    }

    @Test
    void testGetBookByAuthor() throws Exception {
        mockMvc.perform(get("/books?author=" + "JAVA Test"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bookDataDTOList[*].author", Matchers.hasItem("JAVA Test")));
    }

    @Test
    void testSaveBook() throws Exception {
        BookDataDTO bookDataDTO = new BookDataDTO();
        bookDataDTO.setAuthor("JAVA Test");
        bookDataDTO.setTitle("Java Test");
        bookDataDTO.setPublishedDate("29-10-2568");
        String json = mapper.writeValueAsString(bookDataDTO);

        mockMvc.perform(post("/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", Matchers.is(200)));

    }

    @ParameterizedTest(name = "Test Save Data: {0}")
    @CsvSource({
            "Test Author, Test Book Title, 03-11-2568",
            "Test Author, Test Invalid Date Title, 31-04-2568",
            "Test Author, Test Leap Year Title, 29-02-2568",
            "'', Test Null Author Title, 03-11-2568",
            "Test Null Title Author, '', 03-11-2568",
    })
    void testSaveBookData(String author, String title, String publishedDate) throws Exception {
        BookDataDTO bookDataDTO = new BookDataDTO();
        bookDataDTO.setAuthor(author);
        bookDataDTO.setTitle(title);
        bookDataDTO.setPublishedDate(publishedDate);
        String json = mapper.writeValueAsString(bookDataDTO);

        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", Matchers.anyOf(
                        Matchers.is(200),
                        Matchers.is(500),
                        Matchers.is(404),
                        Matchers.is(400)
                )));
    }

    @ParameterizedTest(name = "Test Invalid Date: {0}")
    @ValueSource(strings = {
            "29-02-2566",
            "29-02-2565",
            "01-13-2567",
            "31-04-2567",
            "00-01-2567",
            "15-00-2567",
            "32-01-2567",
            "31-02-2567",
            "2567-02-29",
            "29/02/2567",
            "invalid-date",
            ""
    })
    void testInvalidDate(String publishedDate) throws Exception {
        BookDataDTO bookDataDTO = new BookDataDTO();
        bookDataDTO.setAuthor("Invalid Date Test");
        bookDataDTO.setTitle("Invalid Date Book");
        bookDataDTO.setPublishedDate(publishedDate);
        String json = mapper.writeValueAsString(bookDataDTO);

        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", Matchers.is(400)));
    }

    @ParameterizedTest(name = "Testing search by author: {0}")
    @CsvSource({
            "JAVA Test, Test Book by JAVA Test, 03-11-2568",
            "Spring Boot Expert, Test Book by JSpring Boot Expert, 03-11-2568",
            "Microservices Author, Test Book by Microservices Author, 03-11-2568",
            "Clean Code Writer, Test Book by Clean Code Writer, 03-11-2568",
    })
    void testGetBookByAuthors(String author, String title, String publishedDate ) throws Exception {
        BookDataDTO bookDataDTO = new BookDataDTO();
        bookDataDTO.setAuthor(author);
        bookDataDTO.setTitle(title);
        bookDataDTO.setPublishedDate(publishedDate);

        String json = mapper.writeValueAsString(bookDataDTO);

        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk());

        // Then search for it
        mockMvc.perform(get("/books?author=" + author))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bookDataDTOList[*].author", Matchers.hasItem(author)));
    }

}
