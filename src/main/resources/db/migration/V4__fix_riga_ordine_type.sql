ALTER TABLE riga_ordine
    DROP CONSTRAINT chk_totale_riga;

ALTER TABLE riga_ordine
    ALTER COLUMN prezzo_unitario TYPE DOUBLE PRECISION
        USING prezzo_unitario::DOUBLE PRECISION,
    ALTER COLUMN totale_riga TYPE DOUBLE PRECISION
        USING totale_riga::DOUBLE PRECISION;

ALTER TABLE riga_ordine
    ADD CONSTRAINT chk_totale_riga
        CHECK (totale_riga = ROUND((quantita * prezzo_unitario):: NUMERIC, 2)::DOUBLE PRECISION);