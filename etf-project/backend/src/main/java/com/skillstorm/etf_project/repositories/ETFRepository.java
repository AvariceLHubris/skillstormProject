package com.skillstorm.etf_project.repositories;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.skillstorm.etf_project.models.ETF;
import com.skillstorm.etf_project.models.domain.AssetClass;

/**
 * ETFRepository
 */
@Repository
public interface ETFRepository extends JpaRepository<ETF, Integer> {
    Optional<ETF> findByTicker(String ticker);

    Page<ETF> findByTickerStartingWith(String ticker, Pageable pageable);

    Page<ETF> findByTickerStartingWithAndAssetClass(String ticker, AssetClass assetClass, Pageable pageable);

    Page<ETF> findByAssetClass(AssetClass assetClass, Pageable pageable);

    // Similarity is a Postgres feature, though our specifications for the
    // project does not require fully agnostic SQL ORM.
    @Query(value = """
            SELECT e
            FROM ETF e
            WHERE FUNCTION('similarity', e.name, :name) > 0.1
            """, countQuery = """
            SELECT COUNT(e)
            FROM ETF e
            WHERE FUNCTION('similarity', e.name, :name) > 0.1
            """)
    Page<ETF> findByNameFuzzy(@Param("name") String name, Pageable pageable);
}
