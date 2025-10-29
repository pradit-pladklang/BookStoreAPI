package org.com.bookstoreapi;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.com.bookstoreapi.model.dto.BookDataDTO;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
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
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(bookDataDTO);

        mockMvc.perform(post("/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", Matchers.is(200)));

    }

}
