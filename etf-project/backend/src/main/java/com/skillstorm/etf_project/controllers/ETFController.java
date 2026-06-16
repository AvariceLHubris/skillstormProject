package com.skillstorm.etf_project.controllers;

import org.hibernate.validator.constraints.Length;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.etf_project.models.ETF;
import com.skillstorm.etf_project.models.domain.AssetClass;
import com.skillstorm.etf_project.services.ETFService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

import com.skillstorm.etf_project.dtos.ETFDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

/**
 * ETFController
 */
@RestController
@RequestMapping("/etfs")
@CrossOrigin("*")
public class ETFController {
    private final ETFService service;

    public ETFController(ETFService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Iterable<ETF>> get(
            @RequestParam(required = false) @Length(min = 1, max = 6) String tickerStartsWith,
            @RequestParam(required = false) AssetClass assetClass,
            @RequestParam(required = false) @Length(min = 2, max = 25) String name) {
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
    public ResponseEntity<ETF> getByTicker(
            @RequestParam @Length(min = 1, max = 6) @Pattern(regexp = "[A-Z]*") String ticker) {
        return service.getByTicker(ticker);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ETF> getById(@PathVariable("id") @Min(1) int id) {
        return service.getById(id);
    }

    // TODO: ALL OF THE POST / PUT METHODS WITH APPROPRIATE RETURN CODES.
    @PostMapping
    public ResponseEntity<ETF> createOne(@RequestBody @Valid ETF new_etf) {
        return service.createOne(new_etf);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateOneById(@PathVariable("id") @Min(1) int id,
            @RequestBody @Valid ETF updated_etf) {
        return service.updateOne(id, updated_etf);
    }

    @PutMapping
    public ResponseEntity<Void> updateOneByTicker(
            @RequestParam @Length(min = 1, max = 6) @Pattern(regexp = "[A-Z]*") String ticker,
            @RequestBody @Valid ETF updated_etf) {
        return service.updateOneByTicker(ticker, updated_etf);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOne(@PathVariable("id") int id) {
        return service.deleteOneById(id);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteOneByTicker(@RequestParam("ticker") @Length(min = 1, max = 6) String ticker) {
        return service.deleteOneByTicker(ticker);
    }
}
