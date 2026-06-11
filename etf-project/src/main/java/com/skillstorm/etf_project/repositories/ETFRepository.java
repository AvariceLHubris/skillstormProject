package com.skillstorm.etf_project.repositories;


import java.util.List;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.skillstorm.etf_project.models.ETF;
import com.skillstorm.etf_project.models.domain.AssetClass;


/**
 * ETFRepository
 */
@Repository
public interface ETFRepository extends CrudRepository<ETF, Integer>{
    List<ETF> findByTicker(String ticker);
    List<ETF> findByTickerStartingWith(String ticker);
    List<ETF> findByAssetClass(AssetClass assetClass);
} 

