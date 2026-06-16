package com.skillstorm.etf_project.models;

import java.math.BigInteger;
import java.time.LocalDate;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.hibernate.validator.constraints.Length;

import com.skillstorm.etf_project.models.domain.AssetClass;
import com.skillstorm.etf_project.dtos.ETFDto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * ETF model type.
 */
@Entity
@Table(name = "ETFS")
public class ETF {
    @Id
    @Positive
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Length(min = 2, max = 25)
    @Column(name = "name")
    private String name;

    @Length(min = 1, max = 6)
    @Column(name = "ticker")
    private String ticker;

    @PositiveOrZero
    @DecimalMax("1.0")
    @Column(name = "expense_ratio")
    private Float expenseRatio;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "asset_class", columnDefinition = "asset_class_e")
    private AssetClass assetClass;

    @PositiveOrZero
    @Column(name = "net_asset_value")
    private Float netAssetValue;

    @PositiveOrZero
    @Column(name = "assets_under_management")
    private BigInteger assetsUnderManagement;

    @PositiveOrZero
    @Column(name = "number_of_holdings")
    private Integer numberOfHoldings;

    @PastOrPresent
    @Column(name = "inception_date")
    private LocalDate inception_date;

    public ETF() {
    }

    public ETF(Integer id, String name, String ticker, Float expenseRatio, AssetClass assetClass, Float netAssetValue,
            BigInteger assetsUnderManagement, Integer numberOfHoldings, LocalDate inception_date) {
        this.id = id;
        this.name = name;
        this.ticker = ticker.toUpperCase();
        this.expenseRatio = expenseRatio;
        this.assetClass = assetClass;
        this.netAssetValue = netAssetValue;
        this.assetsUnderManagement = assetsUnderManagement;
        this.numberOfHoldings = numberOfHoldings;
        this.inception_date = inception_date;
    }

    public int getId() {
        return id;
    }

    // TODO: Remove this method.
    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker.toUpperCase();
    }

    public float getExpenseRatio() {
        return expenseRatio;
    }

    public void setExpenseRatio(float expenseRatio) {
        this.expenseRatio = expenseRatio;
    }

    public AssetClass getAssetClass() {
        return assetClass;
    }

    public void setAssetClass(AssetClass assetClass) {
        this.assetClass = assetClass;
    }

    public float getNetAssetValue() {
        return netAssetValue;
    }

    public void setNetAssetValue(float netAssetValue) {
        this.netAssetValue = netAssetValue;
    }

    public BigInteger getAssetsUnderManagement() {
        return assetsUnderManagement;
    }

    public void setAssetsUnderManagement(BigInteger assetsUnderManagement) {
        this.assetsUnderManagement = assetsUnderManagement;
    }

    public int getNumberOfHoldings() {
        return numberOfHoldings;
    }

    public void setNumberOfHoldings(int numberOfHoldings) {
        this.numberOfHoldings = numberOfHoldings;
    }

    public LocalDate getInception_date() {
        return inception_date;
    }

    public void setInception_date(LocalDate inception_date) {
        this.inception_date = inception_date;
    }

    // Shorthand, because Rust is better.
    public static ETF from_without_id(ETFDto dto) {
        return new ETF(null, dto.name(), dto.ticker(), dto.expenseRatio(), dto.assetClass(), dto.netAssetValue(),
                dto.assetsUnderManagement(),
                dto.numberOfHoldings(), dto.inception_date());
    }

    public static ETF from_with_id(Integer id, ETFDto dto) {
        return new ETF(id, dto.name(), dto.ticker(), dto.expenseRatio(), dto.assetClass(), dto.netAssetValue(),
                dto.assetsUnderManagement(),
                dto.numberOfHoldings(), dto.inception_date());
    }
}
