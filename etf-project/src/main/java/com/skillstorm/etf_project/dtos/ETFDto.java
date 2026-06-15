package com.skillstorm.etf_project.dtos;

import java.math.BigInteger;
import java.time.LocalDate;

import com.skillstorm.etf_project.models.domain.AssetClass;

/**
 * ETFDto
 */
public record ETFDto(
        Integer id,
        String name,
        String ticker,
        float expenseRatio,
        AssetClass assetClass,
        float netAssetValue,
        BigInteger assetsUnderManagement,
        int numberOfHoldings,
        LocalDate inception_date) {
}
