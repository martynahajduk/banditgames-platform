-- Games
INSERT INTO kdg_platform.games (id, name, description)
VALUES
    ('a1111111-1111-1111-1111-111111111111', 'Tic Tac Toe', 'Classic 3x3 game'),
    ('a2222222-2222-2222-2222-222222222222', 'Connect Four', 'Connect 4 in a row')
    ON CONFLICT (id) DO NOTHING;

-- Achievements
INSERT INTO kdg_platform.achievements (id, game_id, name, description)
VALUES
    ('b1111111-1111-1111-1111-111111111111', 'a1111111-1111-1111-1111-111111111111', 'First Win', 'Win your first game'),
    ('b2222222-2222-2222-2222-222222222222', 'a2222222-2222-2222-2222-222222222222', 'Quick Victory', 'Win in under 2 minutes')
    ON CONFLICT (id) DO NOTHING;

-- Players
INSERT INTO kdg_platform.players (id, name, surname, username)
VALUES
    ('123e4567-e89b-12d3-a456-426614174000', 'John', 'Doe', 'johndoe'),
    ('223e4567-e89b-12d3-a456-426614174001', 'Jane', 'Smith', 'janesmith'),
    ('323e4567-e89b-12d3-a456-426614174002', 'Alice', 'Wonder', 'alice_w')
    ON CONFLICT (id) DO NOTHING;


-- Favourite Games
INSERT INTO kdg_platform.player_favourite_games (player_id, game_id)
VALUES
    ('123e4567-e89b-12d3-a456-426614174000', 'a1111111-1111-1111-1111-111111111111')
    ON CONFLICT DO NOTHING;

-- Favourite Achievements
INSERT INTO kdg_platform.earned_achievements (player_id, achievement_id)
VALUES
    ('223e4567-e89b-12d3-a456-426614174001', 'b2222222-2222-2222-2222-222222222222')
    ON CONFLICT DO NOTHING;

ALTER TABLE kdg_platform.event_publication
ALTER COLUMN event_type TYPE TEXT;

ALTER TABLE kdg_platform.event_publication
ALTER COLUMN listener_id TYPE TEXT;

ALTER TABLE kdg_platform.event_publication
ALTER COLUMN serialized_event TYPE TEXT;

ALTER TABLE kdg_platform.event_publication
ALTER COLUMN event_type TYPE TEXT;

ALTER TABLE kdg_platform.event_publication
ALTER COLUMN listener_id TYPE TEXT;

ALTER TABLE kdg_platform.event_publication
ALTER COLUMN serialized_event TYPE TEXT;