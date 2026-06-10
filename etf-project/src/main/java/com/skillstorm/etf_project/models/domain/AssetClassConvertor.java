package com.skillstorm.etf_project.models.domain;

import java.util.stream.Stream;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * AssetClassConvertor
 */
@Converter(autoApply = true)
public class AssetClassConvertor implements AttributeConverter<AssetClass, String> {

    @Override
    public String convertToDatabaseColumn(AssetClass assetClass) {
        if (assetClass == null) {
            return null;
        }
        return assetClass.getCode();
    }

    @Override
    public AssetClass convertToEntityAttribute(String code) {
        if (code == null) {
            return null;
        }

        return Stream.of(AssetClass.values())
                .filter(c -> c.getCode().equals(code))
                .findFirst()
                .orElseThrow(IllegalArgumentException::new);
    }
}
