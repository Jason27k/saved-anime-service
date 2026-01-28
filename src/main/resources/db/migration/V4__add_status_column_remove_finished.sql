ALTER TABLE saved_anime ADD COLUMN status VARCHAR(20) NOT NULL DEFAULT 'WATCHING';
UPDATE saved_anime SET status = 'COMPLETED' WHERE finished = true;
UPDATE saved_anime SET status = 'WATCHING' WHERE finished = false;
ALTER TABLE saved_anime DROP COLUMN finished;