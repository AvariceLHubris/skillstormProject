package com.skillstorm.etf_project.controllers;

import java.util.Set;

import org.hibernate.validator.constraints.Length;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.skillstorm.etf_project.models.ETF;
import com.skillstorm.etf_project.models.domain.AssetClass;
import com.skillstorm.etf_project.services.ETFService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

/**
 * ETFController - The main application entrypoint.
 */
@RestController
@RequestMapping("/etfs")
@CrossOrigin("*")
public class ETFController {
    private static final Set<String> SORTABLE_FIELDS = Set.of(
            "id",
            "name",
            "ticker",
            "expenseRatio",
            "assetClass",
            "netAssetValue",
            "assetsUnderManagement",
            "numberOfHoldings",
            "inceptionDate");

    private final ETFService service;

    public ETFController(ETFService service) {
        this.service = service;
    }

    // Create a Page request from the request params.
    private Pageable createPageable(int page, int size, String sortBy, Sort.Direction direction,
            boolean allowUnsortedDefault) {

        if (sortBy == null || sortBy.isBlank()) {
            // In case sort & unsort are both there, assume we don't need sorting.
            if (allowUnsortedDefault) {
                return PageRequest.of(page, size);
            }
            return PageRequest.of(page, size, Sort.by(direction, "ticker"));
        }

        
        // TODO: Move this elsewhere. The rest of the error handling is in the service.
        if (!SORTABLE_FIELDS.contains(sortBy)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unsupported sort field: " + sortBy);
        }

        return PageRequest.of(page, size, Sort.by(direction, sortBy));
    }

    @GetMapping
    public ResponseEntity<Page<ETF>> get(
            @RequestParam(required = false) @Length(min = 1, max = 6) String tickerStartsWith,
            @RequestParam(required = false) AssetClass assetClass,
            @RequestParam(required = false) @Length(min = 2, max = 25) String name,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction) {

        Pageable pageable = createPageable(page, size, sortBy, direction, name != null);

        // Ticker is considered more specific than name, even on a partial match.
        if (tickerStartsWith != null && assetClass != null) {
            return service.getAllByTickerStartingWithAssetClass(tickerStartsWith, assetClass, pageable);
        }
        if (tickerStartsWith != null) {
            return service.getAllByTickerStarting(tickerStartsWith, pageable);
        }
        if (name != null) {
            return service.getAllByNameFuzzy(name, pageable);
        }
        if (assetClass != null) {
            return service.getAllByAssetClass(assetClass, pageable);
        }
        return service.getAll(pageable);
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
