CREATE TABLE country_sequence (
    country_code VARCHAR(3) PRIMARY KEY,
    last_number INT NOT NULL
);

INSERT INTO country_sequence (country_code, last_number)
SELECT sub.country_code, sub.site_count
FROM (
    SELECT
        CASE country
            WHEN 'Egypt' THEN 'EGY'
            WHEN 'France' THEN 'FRA'
            WHEN 'Spain' THEN 'ESP'
            WHEN 'Saudi Arabia' THEN 'SAU'
            WHEN 'United Arab Emirates' THEN 'UAE'
            WHEN 'Germany' THEN 'GER'
            WHEN 'Italy' THEN 'ITA'
            WHEN 'United Kingdom' THEN 'GBR'
            WHEN 'United States' THEN 'USA'
            WHEN 'Morocco' THEN 'MAR'
            WHEN 'Romania' THEN 'ROU'
            WHEN 'Belgium' THEN 'BEL'
            ELSE 'OTH'
        END AS country_code,
        COUNT(*) AS site_count
    FROM sites
    GROUP BY country
) sub;
