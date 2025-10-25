package com.rafavallin.investment.repository;

import com.rafavallin.investment.model.Investment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvestmentRepository extends JpaRepository<Investment, Long> {
}
