package com.skillstorm.etf_project.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.skillstorm.etf_project.models.ETF;
import com.skillstorm.etf_project.models.domain.AssetClass;
import com.skillstorm.etf_project.dtos.ETFDto;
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

    public ResponseEntity<Iterable<ETF>> getAll() {
        return ResponseEntity.ok(repo.findAll());
    }

    public ResponseEntity<ETF> getById(int id) {
        Optional<ETF> result = repo.findById(id);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result.get());
    }

    public ResponseEntity<ETF> getByTicker(String ticker) {
        Optional<ETF> result = repo.findByTicker(ticker);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result.get());
    }

    public ResponseEntity<Iterable<ETF>> getAllByAssetClass(AssetClass assetClass) {
        List<ETF> result = repo.findByAssetClass(assetClass);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    public ResponseEntity<Iterable<ETF>> getAllByTickerStarting(String ticker) {
        List<ETF> result = repo.findByTickerStartingWith(ticker);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    public ResponseEntity<Iterable<ETF>> getAllByTickerStartingWithAssetClass(String ticker, AssetClass assetClass) {
        ResponseEntity<Iterable<ETF>> result = getAllByTickerStarting(ticker);

        List<ETF> filtered_result = StreamSupport.stream(result.getBody().spliterator(), false)
                .filter(etf -> etf
                        .getAssetClass()
                        .equals(assetClass))
                .collect(Collectors.toList());

        if (filtered_result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(filtered_result);
    }

    public ResponseEntity<Iterable<ETF>> getAllByNameFuzzy(String name) {
        List<ETF> result = repo.findByNameFuzzy(name);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    public ResponseEntity<ETF> createOne(ETF etf) {
        if (this.repo.findByTicker(etf.getTicker()).isEmpty()) {
            return ResponseEntity.status(201).body(this.repo.save(etf));
        }
        return ResponseEntity.status(409).build();
    }

    public ResponseEntity<Void> updateOne(Integer id, ETF etf) {
        if (this.repo.existsById(id)) {
            etf.setId(id);
            this.repo.save(etf);
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.status(404).build();
    }

    public ResponseEntity<Void> updateOneByTicker(String ticker, ETF etf) {
        Optional<ETF> result = this.repo.findByTicker(ticker);
        if (this.repo.findByTicker(ticker).isPresent()) {
            etf.setId(result.get().getId());
            this.repo.save(etf);
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.status(404).build();
    }

    public ResponseEntity<Void> deleteOneById(int id) {
        // 404 when not found.
        if (this.repo.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // Deletion and success when id exists.
        this.repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    public ResponseEntity<Void> deleteOneByTicker(String ticker) {
        // 404 when not found.
        Optional<ETF> existing = this.repo.findByTicker(ticker);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // Deletion and success when id exists.
        this.repo.delete(existing.get());
        return ResponseEntity.noContent().build();
    }
}
