package com.rafavallin.investment.controller;

import com.rafavallin.investment.dto.InvestmentDto;
import com.rafavallin.investment.service.InvestmentService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/investments")
public class InvestmentController {

    private final InvestmentService service;

    public InvestmentController(InvestmentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InvestmentDto create(@Validated @RequestBody InvestmentDto dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public InvestmentDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<InvestmentDto> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public InvestmentDto update(@PathVariable Long id, @Validated @RequestBody InvestmentDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
