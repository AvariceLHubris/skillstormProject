-- Add data to the table.

INSERT INTO ETFS (
    name,
    ticker,
    expense_ratio,
    asset_class,
    net_asset_value,
    assets_under_management,
    number_of_holdings,
    inception_date
) VALUES
('Vanguard S&P 500', 'VOO', 0.0003, 'Equity', 500.25, 450000000000, 505, '2010-09-07'),
('SPDR S&P 500', 'SPY', 0.000945, 'Equity', 498.10, 520000000000, 503, '1993-01-22'),
('iShares Core S&P', 'IVV', 0.0003, 'Equity', 501.75, 470000000000, 507, '2000-05-15'),
('Vanguard Total Stock', 'VTI', 0.0003, 'Equity', 255.40, 395000000000, 3700, '2001-05-24'),
('Invesco QQQ', 'QQQ', 0.0020, 'Equity', 435.80, 260000000000, 101, '1999-03-10'),
('Schwab US Dividend', 'SCHD', 0.0006, 'Equity', 78.45, 60000000000, 104, '2011-10-20'),
('iShares MSCI EAFE', 'EFA', 0.0033, 'Equity', 79.22, 53000000000, 785, '2001-08-14'),
('Vanguard FTSE Dev', 'VEA', 0.0005, 'Equity', 49.30, 125000000000, 4060, '2007-07-20'),
('Vanguard Emerging', 'VWO', 0.0008, 'Equity', 43.15, 76000000000, 5700, '2005-03-04'),
('iShares Russell 2000', 'IWM', 0.0019, 'Equity', 205.60, 65000000000, 1985, '2000-05-22'),
('Vanguard Total Bond', 'BND', 0.0003, 'Fixed Income', 72.85, 105000000000, 11200, '2007-04-03'),
('iShares Core US Bond', 'AGG', 0.0003, 'Fixed Income', 97.40, 112000000000, 11800, '2003-09-22'),
('iShares 20Y Treasury', 'TLT', 0.0015, 'Fixed Income', 92.55, 49000000000, 45, '2002-07-22'),
('Vanguard Short Bond', 'BSV', 0.0004, 'Fixed Income', 76.15, 32000000000, 2700, '2007-04-03'),
('iShares TIPS Bond', 'TIP', 0.0019, 'Fixed Income', 107.25, 18000000000, 55, '2003-12-04'),
('SPDR Gold Shares', 'GLD', 0.0040, 'Commodity', 215.70, 58000000000, 1, '2004-11-18'),
('iShares Silver Trust', 'SLV', 0.0050, 'Commodity', 26.40, 12000000000, 1, '2006-04-21'),
('United States Oil', 'USO', 0.0060, 'Commodity', 78.90, 1500000000, 12, '2006-04-10'),
('Invesco DB Commodity', 'DBC', 0.0085, 'Commodity', 23.75, 2200000000, 14, '2006-02-03'),
('Vanguard Real Estate', 'VNQ', 0.0012, 'Real Estate', 86.35, 36000000000, 160, '2004-09-23'),
('Schwab US REIT', 'SCHH', 0.0007, 'Real Estate', 20.10, 6500000000, 130, '2011-01-13'),
('iShares US Real Est', 'IYR', 0.0040, 'Real Estate', 89.80, 4200000000, 82, '2000-06-12'),
('SPDR Global Real Est', 'RWO', 0.0050, 'Real Estate', 43.25, 1400000000, 210, '2008-05-07'),
('iShares Core Growth', 'AOR', 0.0015, 'Multi-Asset', 57.60, 2300000000, 9500, '2008-11-04'),
('iShares Core Moderate', 'AOM', 0.0015, 'Multi-Asset', 42.30, 1800000000, 9200, '2008-11-04');

