package com.skillstorm.etf_project.controllers;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.etf_project.models.ETF;
import com.skillstorm.etf_project.models.domain.AssetClass;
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

    // TODO: AssetClass conversion from case sensitive string.
    // TODO: Add non-fuzzy name search.
    @GetMapping
    public ResponseEntity<Iterable<ETF>> get(
            @RequestParam(required = false) String ticker,
            @RequestParam(required = false) Integer id,
            @RequestParam(required = false) AssetClass assetClass,
            @RequestParam(required = false) String name) {
        // ID is the most specific, so in a conflict we fetch with that.
        if (id != null) {
            return service.getById(id);
        }
        // Ticker is considered more specific than name, even on a partial match.
        if (ticker != null && assetClass != null) {
            return service.getAllByTickerStartingWithAssetClass(ticker, assetClass);
        }
        if (ticker != null) {
            return service.getAllByTickerStarting(ticker);
        }
        if (name != null) {
            return service.getAllByNameFuzzy(name);
        }
        if (assetClass != null) {
            return service.getAllByAssetClass(assetClass);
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
