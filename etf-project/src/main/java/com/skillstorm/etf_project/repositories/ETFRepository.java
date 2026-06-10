package com.skillstorm.etf_project.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.skillstorm.etf_project.models.ETF;

/**
 * ETFRepository
 */
@Repository
public interface ETFRepository extends CrudRepository<ETF, Integer>{
    // TODO: Add custom methods here.
} 

