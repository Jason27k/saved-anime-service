ALTER TABLE saved_anime 
ADD CONSTRAINT check_episode_positive CHECK (episode >= 1);

ALTER TABLE saved_anime 
ADD CONSTRAINT check_status_valid 
CHECK (status IN ('WATCHING', 'COMPLETED', 'DROPPED'));