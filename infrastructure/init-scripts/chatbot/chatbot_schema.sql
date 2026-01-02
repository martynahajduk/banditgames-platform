CREATE SCHEMA IF NOT EXISTS kdg_chatbot;

CREATE EXTENSION IF NOT EXISTS vector;

CREATE TABLE kdg_chatbot.games (
                                   id SERIAL PRIMARY KEY,
                                   code VARCHAR(50) UNIQUE NOT NULL,
                                   name VARCHAR(100) NOT NULL,
                                   description TEXT
);

CREATE TABLE kdg_chatbot.game_rules (
                                        id SERIAL PRIMARY KEY,
                                        game_id INTEGER REFERENCES kdg_chatbot.games(id),
                                        section VARCHAR(200),
                                        content TEXT NOT NULL
);

CREATE TABLE kdg_chatbot.platform_faqs (
                                           id SERIAL PRIMARY KEY,
                                           question TEXT UNIQUE NOT NULL,
                                           answer TEXT NOT NULL,
                                           embedding VECTOR(1024) NOT NULL

);


CREATE TABLE kdg_chatbot.documents (
                                       id SERIAL PRIMARY KEY,
                                       game_code VARCHAR(50) NOT NULL,
                                       content TEXT NOT NULL,
                                       embedding VECTOR(1024) NOT NULL
);


