-- Setup table, types, and plugins.

CREATE EXTENSION IF NOT EXISTS pg_trgm;

CREATE TYPE ASSET_CLASS_E AS ENUM (
    'EQUITY',
    'FIXED_INCOME',
    'COMMODITY',
    'REAL_ESTATE',
    'MULTI_ASSET'
);

CREATE TABLE ETFS (
    id INT NOT NULL GENERATED ALWAYS AS IDENTITY,
    name VARCHAR(25) NOT NULL,
    ticker VARCHAR(6) NOT NULL UNIQUE,
    expense_ratio FLOAT NOT NULL,
    asset_class ASSET_CLASS_E NOT NULL,
    net_asset_value FLOAT NOT NULL,
    assets_under_management BIGINT NOT NULL,
    number_of_holdings INT NOT NULL,
    inception_date DATE NOT NULL,

    CONSTRAINT VALID_EXPENSE_RATIO CHECK (expense_ratio > 0 AND expense_ratio < 1),
    CONSTRAINT POSITIVE_NO_OF_HOLDINGS CHECK (number_of_holdings > 0),
    CONSTRAINT POSITIVE_NAV CHECK (net_asset_value > 0),
    CONSTRAINT POSITIVE_AUM CHECK (assets_under_management > 0),
    CONSTRAINT ETFS_PK PRIMARY KEY(id)
);
