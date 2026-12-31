package com.example.booksapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasItems;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BooksApiValidationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createBookWithValidDetailsSucceeds() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson(
                                "Clean Code",
                                "Robert C. Martin",
                                "Programming",
                                5,
                                "978-0-306-40616-4")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.isbn").value("978-0-306-40616-4"));
    }

    @Test
    void emptyTitleReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson(
                                "",
                                "Robert C. Martin",
                                "Programming",
                                5,
                                "978-0-306-40615-7")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors[*].field").value(hasItem("title")));
    }

    @Test
    void emptyAuthorReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson(
                                "Clean Code",
                                "",
                                "Programming",
                                5,
                                "978-0-306-40615-7")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors[*].field").value(hasItem("author")));
    }

    @Test
    void negativeQuantityReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson(
                                "Clean Code",
                                "Robert C. Martin",
                                "Programming",
                                -1,
                                "978-0-306-40615-7")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors[*].field").value(hasItem("quantity")));
    }

    @Test
    void invalidIsbnFormatReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson(
                                "Clean Code",
                                "Robert C. Martin",
                                "Programming",
                                5,
                                "not-an-isbn")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors[*].field").value(hasItem("isbn")));
    }

    @Test
    void invalidIsbnChecksumReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson(
                                "Clean Code",
                                "Robert C. Martin",
                                "Programming",
                                5,
                                "978-0-306-40615-8")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors[*].field").value(hasItem("isbn")));
    }

    @Test
    void validIsbn10Passes() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson(
                                "The Pragmatic Programmer",
                                "Andrew Hunt",
                                "Programming",
                                3,
                                "0-306 40615-2")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.isbn").value("0-306 40615-2"));
    }

    @Test
    void validIsbn13Passes() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson(
                                "Design Patterns",
                                "Gang of Four",
                                "Programming",
                                2,
                                "978-0-306-40615-7")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.isbn").value("978-0-306-40615-7"));
    }

    @Test
    void missingBookReturnsNotFound() throws Exception {
        mockMvc.perform(get("/api/books/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.title").value("Resource Not Found"))
                .andExpect(jsonPath("$.instance").value("/api/books/999999"));
    }

    @Test
    void multipleInvalidFieldsAreReturnedTogether() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson(
                                "",
                                "",
                                "Programming",
                                -1,
                                "invalid")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Validation Failed"))
                .andExpect(jsonPath("$.fieldErrors[*].field")
                        .value(hasItems("title", "author", "quantity", "isbn")));
    }

    private String requestJson(
            String title,
            String author,
            String category,
            int quantity,
            String isbn) {

        return """
                {
                  "title": "%s",
                  "author": "%s",
                  "category": "%s",
                  "quantity": %d,
                  "isbn": "%s"
                }
                """.formatted(title, author, category, quantity, isbn);
    }
}
