package com.rafavallin.investment.service.impl;

import com.rafavallin.investment.dto.InvestmentDto;
import com.rafavallin.investment.exception.NotFoundException;
import com.rafavallin.investment.model.Investment;
import com.rafavallin.investment.repository.InvestmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InvestmentServiceImplTest {

    @Mock
    private InvestmentRepository repository;

    @InjectMocks
    private InvestmentServiceImpl service;

    private Investment sampleInvestment;
    private InvestmentDto sampleDto;

    @BeforeEach
    void setUp() {
        sampleInvestment = Investment.builder()
                .id(1L)
                .name("Sample")
                .amount(new BigDecimal("100.00"))
                .currency("BRL")
                .build();

        sampleDto = InvestmentDto.builder()
                .id(1L)
                .name("Sample")
                .amount(new BigDecimal("100.00"))
                .currency("BRL")
                .build();
    }

    @Test
    void create_shouldSaveAndReturnDto() {
        when(repository.save(any(Investment.class))).thenReturn(sampleInvestment);

        InvestmentDto result = service.create(sampleDto);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Sample");

        verify(repository, times(1)).save(any(Investment.class));
    }

    @Test
    void getById_whenExists_shouldReturnDto() {
        when(repository.findById(1L)).thenReturn(Optional.of(sampleInvestment));

        InvestmentDto result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void getById_whenNotFound_shouldThrow() {
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.getById(2L));

        verify(repository, times(1)).findById(2L);
    }

    @Test
    void getAll_shouldReturnList() {
        when(repository.findAll()).thenReturn(List.of(sampleInvestment));

        List<InvestmentDto> list = service.getAll();

        assertThat(list).isNotEmpty();
        assertThat(list.get(0).getName()).isEqualTo("Sample");
        verify(repository, times(1)).findAll();
    }

    @Test
    void update_whenExists_shouldReturnUpdated() {
        InvestmentDto updatedDto = InvestmentDto.builder()
                .name("Updated")
                .amount(new BigDecimal("200.00"))
                .currency("USD")
                .build();

        when(repository.findById(1L)).thenReturn(Optional.of(sampleInvestment));
        when(repository.save(any(Investment.class))).thenAnswer(inv -> inv.getArgument(0));

        InvestmentDto result = service.update(1L, updatedDto);

        assertThat(result.getName()).isEqualTo("Updated");
        assertThat(result.getAmount()).isEqualByComparingTo(new BigDecimal("200.00"));
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).save(any(Investment.class));
    }

    @Test
    void delete_whenExists_shouldCallDelete() {
        when(repository.existsById(1L)).thenReturn(true);

        service.delete(1L);

        verify(repository, times(1)).existsById(1L);
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void delete_whenNotExists_shouldThrow() {
        when(repository.existsById(2L)).thenReturn(false);

        assertThrows(NotFoundException.class, () -> service.delete(2L));

        verify(repository, times(1)).existsById(2L);
        verify(repository, never()).deleteById(anyLong());
    }
}
