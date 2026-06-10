package com.skillstorm.etf_project.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.etf_project.models.ETF;
import com.skillstorm.etf_project.services.ETFService;

/**
 * ETFController
 */
@RestController
@RequestMapping("/etfs")
public class ETFController {
    private final ETFService service;

	public ETFController(ETFService service) {
		this.service = service;
	}


    @GetMapping
    public Iterable<ETF> getAll() {
        return service.getAll();
    }
}
