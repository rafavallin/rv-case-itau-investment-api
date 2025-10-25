package com.rafavallin.investment.service.impl;

import com.rafavallin.investment.dto.InvestmentDto;
import com.rafavallin.investment.exception.NotFoundException;
import com.rafavallin.investment.model.Investment;
import com.rafavallin.investment.repository.InvestmentRepository;
import com.rafavallin.investment.service.InvestmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvestmentServiceImpl implements InvestmentService {

    private final InvestmentRepository repository;

    public InvestmentServiceImpl(InvestmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public InvestmentDto create(InvestmentDto dto) {
        Investment entity = toEntity(dto);
        Investment saved = repository.save(entity);
        return toDto(saved);
    }

    @Override
    public InvestmentDto getById(Long id) {
        Investment inv = repository.findById(id).orElseThrow(() -> new NotFoundException("Investment not found: " + id));
        return toDto(inv);
    }

    @Override
    public List<InvestmentDto> getAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public InvestmentDto update(Long id, InvestmentDto dto) {
        Investment existing = repository.findById(id).orElseThrow(() -> new NotFoundException("Investment not found: " + id));
        existing.setName(dto.getName());
        existing.setAmount(dto.getAmount());
        existing.setCurrency(dto.getCurrency());
        Investment updated = repository.save(existing);
        return toDto(updated);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Investment not found: " + id);
        }
        repository.deleteById(id);
    }

    // simple mappers
    private InvestmentDto toDto(Investment inv) {
        return InvestmentDto.builder()
                .id(inv.getId())
                .name(inv.getName())
                .amount(inv.getAmount())
                .currency(inv.getCurrency())
                .build();
    }

    private Investment toEntity(InvestmentDto dto) {
        return Investment.builder()
                .id(dto.getId())
                .name(dto.getName())
                .amount(dto.getAmount())
                .currency(dto.getCurrency())
                .build();
    }
}
