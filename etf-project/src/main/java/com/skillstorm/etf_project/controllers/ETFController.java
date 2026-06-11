package com.skillstorm.etf_project.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.etf_project.models.ETF;
import com.skillstorm.etf_project.services.ETFService;

import jakarta.websocket.server.PathParam;

import com.skillstorm.etf_project.dtos.ETFDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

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
    public ResponseEntity<Iterable<ETF>> get(@RequestParam(required = false) String ticker,
            @RequestParam(required = false) Integer id) {
        // ID is the most specific, so in a conflict we fetch with that.
        if (id != null) {
            return service.getById(id);
        }
        if (ticker != null) {
            return service.getAllByTickerStarting(ticker);
        }
        return service.getAll();
    }

    @PostMapping
    public ResponseEntity<ETF> createOne(@RequestBody ETFDto new_etf) {
        return service.createOne(new_etf);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ETF> deleteOneByID(@PathVariable("id") int id) {
        return service.deleteOneById(id);
    }

}
