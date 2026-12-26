package com.abhinavkanth.Expence.Tracker.App;

import org.junit.jupiter.api.Test;
<<<<<<< HEAD
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApplicationTests {

    @Autowired
    private MockMvc mockMvc;

=======
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ApplicationTests {

>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee
    @Test
    void contextLoads() {
    }

<<<<<<< HEAD
    @Test
    void expenseApiRequiresAuthentication() throws Exception {
        mockMvc.perform(get("/api/expenses").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isUnauthorized());
    }

=======
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee
}
