CREATE SCHEMA IF NOT EXISTS kdg_platform;
CREATE SCHEMA IF NOT EXISTS kdg_tic_tac_toe;
CREATE SCHEMA IF NOT EXISTS logging;

CREATE TABLE IF NOT EXISTS kdg_platform.games (
                       id UUID PRIMARY KEY,
                       name TEXT NOT NULL,
                       description TEXT
);




-- ALTER TABLE kdg_platform.event_publication
-- ALTER COLUMN serialized_event TYPE TEXT;


CREATE TABLE IF NOT EXISTS kdg_platform.achievements (
                              id UUID PRIMARY KEY,
                              game_id UUID NOT NULL REFERENCES kdg_platform.games(id) ON DELETE CASCADE,
                              name TEXT NOT NULL,
                              description TEXT
);

CREATE TABLE IF NOT EXISTS kdg_platform.players (
                                       id UUID PRIMARY KEY,
                                       name TEXT NOT NULL,
                                       surname TEXT NOT NULL,
                                       username TEXT NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS kdg_platform.player_friends (
                                                           player_id UUID NOT NULL,
                                                           friend_id UUID NOT NULL,
                                                           PRIMARY KEY (player_id, friend_id),
                                                           FOREIGN KEY (player_id) REFERENCES kdg_platform.players(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS kdg_platform.player_pending_invitations (
                                                                       player_id UUID NOT NULL,
                                                                       sender_id UUID NOT NULL,
                                                                       PRIMARY KEY (player_id, sender_id),
                                                                       FOREIGN KEY (player_id) REFERENCES kdg_platform.players(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS kdg_platform.player_favourite_games (
                                                                   player_id UUID NOT NULL,
                                                                   game_id UUID NOT NULL,
                                                                   PRIMARY KEY (player_id, game_id),
                                                                   FOREIGN KEY (player_id) REFERENCES kdg_platform.players(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS kdg_platform.player_achievements (
                                                                player_id UUID NOT NULL,
                                                                achievement_id UUID NOT NULL,
                                                                PRIMARY KEY (player_id, achievement_id),
                                                                FOREIGN KEY (player_id) REFERENCES kdg_platform.players(id) ON DELETE CASCADE
);


