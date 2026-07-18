ALTER TABLE sites ADD COLUMN site_code VARCHAR(20);

UPDATE sites SET site_code = sub.new_code
FROM (
    SELECT id,
        (CASE country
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
        END || '-' || LPAD(ROW_NUMBER() OVER (PARTITION BY country ORDER BY id)::TEXT, 3, '0')) AS new_code
    FROM sites
) sub
WHERE sites.id = sub.id;

ALTER TABLE sites ALTER COLUMN site_code SET NOT NULL;
ALTER TABLE sites ADD CONSTRAINT uk_site_code UNIQUE (site_code);
