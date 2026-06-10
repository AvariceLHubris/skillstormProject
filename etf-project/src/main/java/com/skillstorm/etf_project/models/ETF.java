package com.skillstorm.etf_project.models;

import java.math.BigInteger;
import java.time.LocalDate;

import com.skillstorm.etf_project.models.domain.AssetClass;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * ETF
 */
@Entity
@Table(name = "ETFS")
public class ETF {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "name")
    private String name;
    @Column(name = "ticker")
    private String ticker;
    @Column(name = "expense_ratio")
    private float expenseRatio;

    @Column(name = "asset_class")
    private AssetClass assetClass;
    @Column(name = "net_asset_value")
    private float netAssetValue;
    @Column(name = "assets_under_management")
    private BigInteger assetsUnderManagement;
    @Column(name = "number_of_holdings")
    private int numberOfHoldings;
    @Column(name = "inception_date")
    private LocalDate inception_date;

    public ETF() {
    }

    public ETF(int id, String name, String ticker, float expenseRatio, AssetClass assetClass, float netAssetValue,
            BigInteger assetsUnderManagement, int numberOfHoldings, LocalDate inception_date) {
        this.id = id;
        this.name = name;
        this.ticker = ticker;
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
	public void setId(int id) {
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
		this.ticker = ticker;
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
}
