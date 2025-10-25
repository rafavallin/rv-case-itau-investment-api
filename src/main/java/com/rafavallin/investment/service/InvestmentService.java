package com.rafavallin.investment.service;

import com.rafavallin.investment.dto.InvestmentDto;

import java.util.List;

public interface InvestmentService {
    InvestmentDto create(InvestmentDto dto);
    InvestmentDto getById(Long id);
    List<InvestmentDto> getAll();
    InvestmentDto update(Long id, InvestmentDto dto);
    void delete(Long id);
}
