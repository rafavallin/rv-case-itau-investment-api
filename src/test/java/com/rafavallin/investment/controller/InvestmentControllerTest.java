package com.rafavallin.investment.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rafavallin.investment.dto.InvestmentDto;
import com.rafavallin.investment.exception.GlobalExceptionHandler;
import com.rafavallin.investment.service.InvestmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class InvestmentControllerTest {

    private MockMvc mockMvc;

    @Mock
    private InvestmentService service;

    @InjectMocks
    private InvestmentController controller;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private InvestmentDto sampleDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        sampleDto = InvestmentDto.builder()
                .id(1L)
                .name("Sample")
                .amount(new BigDecimal("100.00"))
                .currency("BRL")
                .build();
    }

    @Test
    void create_shouldReturnCreated() throws Exception {
        when(service.create(any(InvestmentDto.class))).thenReturn(sampleDto);

        mockMvc.perform(post("/api/investments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Sample"));

        verify(service, times(1)).create(any(InvestmentDto.class));
    }

    @Test
    void getById_shouldReturnDto() throws Exception {
        when(service.getById(1L)).thenReturn(sampleDto);

        mockMvc.perform(get("/api/investments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Sample"));

        verify(service, times(1)).getById(1L);
    }

    @Test
    void getAll_shouldReturnList() throws Exception {
        when(service.getAll()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/api/investments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("[0].id").value(1));

        verify(service, times(1)).getAll();
    }

    @Test
    void update_shouldReturnUpdated() throws Exception {
        InvestmentDto updated = InvestmentDto.builder()
                .id(1L)
                .name("Updated")
                .amount(new BigDecimal("200.00"))
                .currency("USD")
                .build();

        when(service.update(eq(1L), any(InvestmentDto.class))).thenReturn(updated);

        mockMvc.perform(put("/api/investments/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated"));

        verify(service, times(1)).update(eq(1L), any(InvestmentDto.class));
    }

    @Test
    void delete_shouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/investments/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).delete(1L);
    }
}
