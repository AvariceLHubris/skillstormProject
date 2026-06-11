package com.skillstorm.etf_project.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.skillstorm.etf_project.models.ETF;
import com.skillstorm.etf_project.models.domain.AssetClass;

/**
 * ETFRepository
 */
@Repository
public interface ETFRepository extends CrudRepository<ETF, Integer> {
    List<ETF> findByTicker(String ticker);

    List<ETF> findByTickerStartingWith(String ticker);

    List<ETF> findByAssetClass(AssetClass assetClass);

    // Similarity is a Postgres feature, though our specifications for the
    // project does not require fully agnostic SQL ORM.
    @NativeQuery("""
            SELECT * FROM ETFS E
            WHERE SIMILARITY(E.NAME, :name) > 0.1
            ORDER BY SIMILARITY(E.NAME, :name)""")
    List<ETF> findByNameFuzzy(String name);
}
