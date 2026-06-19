package com.skillstorm.etf_project.services;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.skillstorm.etf_project.models.ETF;
import com.skillstorm.etf_project.models.domain.AssetClass;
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

    public ResponseEntity<Page<ETF>> getAll(Pageable pageable) {
        return ResponseEntity.ok(repo.findAll(pageable));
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

    public ResponseEntity<Page<ETF>> getAllByAssetClass(AssetClass assetClass, Pageable pageable) {
        Page<ETF> result = repo.findByAssetClass(assetClass, pageable);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    public ResponseEntity<Page<ETF>> getAllByTickerStarting(String ticker, Pageable pageable) {
        Page<ETF> result = repo.findByTickerStartingWith(ticker, pageable);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    public ResponseEntity<Page<ETF>> getAllByTickerStartingWithAssetClass(String ticker, AssetClass assetClass,
            Pageable pageable) {
        Page<ETF> result = repo.findByTickerStartingWithAndAssetClass(ticker, assetClass, pageable);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    public ResponseEntity<Page<ETF>> getAllByNameFuzzy(String name, Pageable pageable) {
        Page<ETF> result = repo.findByNameFuzzy(name, pageable);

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
