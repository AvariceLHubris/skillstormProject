package com.skillstorm.etf_project.controllers;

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

import com.skillstorm.etf_project.dtos.ETFDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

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

    // TODO: ADD VALIDATION.
    // TODO: AssetClass conversion from case sensitive string.
    // TODO: Add non-fuzzy name search.
    @GetMapping
    public ResponseEntity<Iterable<ETF>> get(
            @RequestParam(required = false) String tickerStartsWith,
            @RequestParam(required = false) AssetClass assetClass,
            @RequestParam(required = false) String name) {
        // Ticker is considered more specific than name, even on a partial match.
        if (tickerStartsWith != null && assetClass != null) {
            return service.getAllByTickerStartingWithAssetClass(tickerStartsWith, assetClass);
        }
        if (tickerStartsWith != null) {
            return service.getAllByTickerStarting(tickerStartsWith);
        }
        if (name != null) {
            return service.getAllByNameFuzzy(name);
        }
        if (assetClass != null) {
            return service.getAllByAssetClass(assetClass);
        }
        return service.getAll();
    }

    @GetMapping(params = "ticker")
    public ResponseEntity<ETF> getByTicker(@RequestParam String ticker) {
        return service.getByTicker(ticker);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ETF> getById(@PathVariable("id") int id) {
        return service.getById(id);
    }

    // TODO: ALL OF THE POST / PUT METHODS WITH APPROPRIATE RETURN CODES.
    @PostMapping
    public ResponseEntity<ETF> createOne(@RequestBody ETFDto new_etf) {
        return service.createOne(new_etf);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> putMethodName(@PathVariable("id") int id, @RequestBody ETFDto updated_etf) {
        return service.updateOne(id, updated_etf);
    }

    // TODO: ADD BATCH DELETION
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOne(@PathVariable("id") int id) {
        return service.deleteOneById(id);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteOneByTicker(@RequestParam("ticker") String ticker) {
        return service.deleteOneByTicker(ticker);
    }
}
