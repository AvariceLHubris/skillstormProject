package com.skillstorm.etf_project.models.domain;

public enum AssetClass {
    Equity("Equity"),
    FixedIncome("Fixed Income"),
    Commodity("Commodity"),
    RealEstate("Real Estate"),
    MultiAsset("Multi-Asset");

    private final String code;

    private AssetClass(String code) {
        this.code = code;
    }

    public String getCode() {
        return this.code;
    }
}
