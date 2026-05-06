CREATE TABLE IF NOT EXISTS climbers
(
    id              IDENTITY PRIMARY KEY,
    full_name       VARCHAR(255)                  NOT NULL,
    nickname        VARCHAR(255)                  NOT NULL,
    birth_date      DATE                          NOT NULL,
    preferred_style ENUM ('sport', 'trad', 'ice') NOT NULL,
    CONSTRAINT climber_nickname_unique UNIQUE (nickname)
);

CREATE TABLE IF NOT EXISTS schools
(
    id                  IDENTITY PRIMARY KEY,
    name                VARCHAR(255) NOT NULL,
    location            VARCHAR(255) NOT NULL,
    access_instructions VARCHAR(500) NOT NULL,
    popularity          INT          NOT NULL,
    CONSTRAINT school_name_unique UNIQUE (name)
);

CREATE TABLE IF NOT EXISTS sectors
(
    id                  IDENTITY PRIMARY KEY,
    name                VARCHAR(255)         NOT NULL,
    latitude            DOUBLE               NOT NULL,
    longitude           DOUBLE               NOT NULL,
    access_instructions VARCHAR(500)         NOT NULL,
    popularity          INT                  NOT NULL,
    terrain_type        ENUM ('rock', 'ice') NOT NULL,
    school_id           BIGINT               NOT NULL,
    FOREIGN KEY (school_id) REFERENCES schools (id) ON DELETE CASCADE,
    CONSTRAINT sector_name_unique UNIQUE (name, school_id)
);

CREATE TABLE IF NOT EXISTS sector_restrictions
(
    id          IDENTITY PRIMARY KEY,
    description VARCHAR(500) NOT NULL,
    start_date  DATE         NOT NULL,
    end_date    DATE         NOT NULL,
    sector_id   BIGINT       NOT NULL,
    FOREIGN KEY (sector_id) REFERENCES sectors (id),
    CHECK start_date <= end_date
);

CREATE TABLE IF NOT EXISTS routes
(
    id             IDENTITY PRIMARY KEY,
    name           VARCHAR(255)                                  NOT NULL,
    route_type     ENUM ('sport', 'trad', 'ice')                 NOT NULL,
    difficulty     VARCHAR(3)                                    NOT NULL,
    status         ENUM ('suitable', 'construction', 'enclosed') NOT NULL,
    reopening_date DATE,
    sector_id      BIGINT                                        NOT NULL,
    creator_id     BIGINT                                        NOT NULL,
    FOREIGN KEY (sector_id) REFERENCES sectors (id),
    FOREIGN KEY (creator_id) REFERENCES climbers (id),
    CONSTRAINT route_name_unique UNIQUE (name, sector_id),
    CHECK (difficulty REGEXP '^\d[abc]?\+?$')
);

CREATE TABLE IF NOT EXISTS route_pitch
(
    id          IDENTITY PRIMARY KEY,
    pitch_index INT                                                                                         NOT NULL,
    length      DOUBLE                                                                                      NOT NULL,
    orientation ENUM ('north', 'south', 'east', 'west', 'northeast', 'northwest', 'southeast', 'southwest') NOT NULL,
    anchor      VARCHAR(100)                                                                                NOT NULL,
    rock_type   VARCHAR(100)                                                                                NOT NULL,
    route_id    BIGINT                                                                                      NOT NULL,
    FOREIGN KEY (route_id) REFERENCES routes (id),
    CONSTRAINT route_pitch_index_unique UNIQUE (pitch_index, route_id)
);

CREATE TABLE IF NOT EXISTS route_restrictions
(
    id          IDENTITY PRIMARY KEY,
    description VARCHAR(500) NOT NULL,
    start_date  DATE         NOT NULL,
    end_date    DATE         NOT NULL,
    route_id    BIGINT       NOT NULL,
    FOREIGN KEY (route_id) REFERENCES routes (id),
    CHECK start_date <= end_date
);