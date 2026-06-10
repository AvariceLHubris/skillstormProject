package com.skillstorm.etf_project.services;

import org.springframework.stereotype.Service;

import com.skillstorm.etf_project.models.ETF;
import com.skillstorm.etf_project.repositories.ETFRepository;

/**
 * ETFService
 */
@Service
public class ETFService {

    private final ETFRepository repo;

    public ETFService(ETFRepository repo) {
        this.repo = repo;
    }
    

    public Iterable<ETF> getAll() {
        return repo.findAll();
    }
}
