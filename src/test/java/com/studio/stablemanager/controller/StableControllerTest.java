package com.studio.stablemanager.controller;

import com.studio.stablemanager.model.Horse;
import com.studio.stablemanager.model.Stable;
import com.studio.stablemanager.model.StableManager;
import com.studio.stablemanager.service.StableService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest // Używamy pełnego kontekstu, by uniknąć problemów z beanami
@AutoConfigureMockMvc
public class StableControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StableService stableService;

    @MockBean
    private StableManager stableManager;

    @Test
    public void testGetAllStables() throws Exception {
        // Przygotowanie danych (Mockowanie)
        Stable s = new Stable("Służewiec", 10);
        Mockito.when(stableManager.getAllStables()).thenReturn(List.of(s));

        // Wykonanie żądania i asercja
        mockMvc.perform(get("/api/stable"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].stableName").value("Służewiec"));
    }

    @Test
    public void testGetHorseRating() throws Exception {
        Mockito.when(stableService.getAverageRating(1L)).thenReturn(5.0);

        mockMvc.perform(get("/api/horse/rating/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("5.0"));
    }

    @Test
    public void testCreateStable() throws Exception {
        mockMvc.perform(post("/api/stable")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"stableName\": \"Nowa\", \"maxCapacity\": 5}"))
                .andExpect(status().isCreated());
    }
}