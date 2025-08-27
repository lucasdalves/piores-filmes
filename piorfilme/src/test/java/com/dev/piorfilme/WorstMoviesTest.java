package com.dev.piorfilme;

import com.dev.piorfilme.repositories.MoviesRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class WorstMoviesTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MoviesRepository moviesRepository;

    @Test
    void testGetWorstMovies() throws Exception {
        mockMvc.perform(get("/api/worst-movies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.min").isArray())
                .andExpect(jsonPath("$.min[0].producer").value("Bo Derek"))
                .andExpect(jsonPath("$.min[0].interval").value(6))
                .andExpect(jsonPath("$.max").isArray())
                .andExpect(jsonPath("$.max[0].producer").value("Bo Derek"))
                .andExpect(jsonPath("$.max[0].interval").value(6));;
    }

}
