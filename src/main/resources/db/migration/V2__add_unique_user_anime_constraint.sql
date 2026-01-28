ALTER TABLE saved_anime
ADD CONSTRAINT uq_saved_anime_user_anime
UNIQUE (user_id, anime_id);