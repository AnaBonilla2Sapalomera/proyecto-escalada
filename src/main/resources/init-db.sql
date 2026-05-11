CREATE TYPE IF NOT EXISTS route_type
    AS ENUM ('sport', 'trad', 'ice');

CREATE TYPE IF NOT EXISTS route_status
    AS ENUM ('suitable', 'construction', 'enclosed');

CREATE TYPE IF NOT EXISTS cardinal_direction
    AS ENUM ('north', 'south', 'east', 'west',
    'northeast', 'northwest', 'southeast', 'southwest');

CREATE TYPE IF NOT EXISTS terrain_type
    AS ENUM ('rock', 'ice');

CREATE TABLE IF NOT EXISTS climbers
(
    id              IDENTITY PRIMARY KEY,
    full_name       VARCHAR(255) NOT NULL,
    nickname        VARCHAR(255) NOT NULL,
    birth_date      DATE         NOT NULL,
    preferred_style route_type   NOT NULL,
    max_route_id    BIGINT,

    CONSTRAINT climber_nickname_unique UNIQUE (nickname)
);

CREATE TABLE IF NOT EXISTS schools
(
    id                  IDENTITY PRIMARY KEY,
    name                VARCHAR(255) NOT NULL,
    location            VARCHAR(255) NOT NULL,
    access_instructions VARCHAR(500) NOT NULL,
    popularity          TINYINT      NOT NULL,

    CONSTRAINT school_name_unique UNIQUE (name)
);

CREATE TABLE IF NOT EXISTS sectors
(
    id                  IDENTITY PRIMARY KEY,
    name                VARCHAR(255) NOT NULL,
    latitude            DOUBLE       NOT NULL,
    longitude           DOUBLE       NOT NULL,
    access_instructions VARCHAR(500) NOT NULL,
    popularity          TINYINT      NOT NULL,
    terrain_type        terrain_type NOT NULL,
    school_id           BIGINT       NOT NULL,

    CONSTRAINT sector_name_unique UNIQUE (name, school_id)
);

CREATE TABLE IF NOT EXISTS routes
(
    id               IDENTITY PRIMARY KEY,
    name             VARCHAR(255) NOT NULL,
    route_type       route_type   NOT NULL,
    difficulty       VARCHAR(3)   NOT NULL,
    status           route_status NOT NULL,
    reopening_date   DATE,
    sector_id        BIGINT       NOT NULL,
    creator_id       BIGINT       NOT NULL,

    difficulty_value TINYINT GENERATED ALWAYS AS (
        CAST(SUBSTRING(difficulty, 1, 1) AS TINYINT) * 10 +
        CASE SUBSTRING(difficulty, 2, 1)
            WHEN 'a' THEN 2
            WHEN 'b' THEN 4
            WHEN 'c' THEN 6
            ELSE 0
            END +
        CASE SUBSTRING(difficulty, 3, 1)
            WHEN '+' THEN 1
            ELSE 0
            END
        ),

    CONSTRAINT route_name_unique UNIQUE (name, sector_id),
    CHECK (difficulty REGEXP '^\d[abc]?\+?$')
);

CREATE TABLE IF NOT EXISTS route_pitch
(
    id          IDENTITY PRIMARY KEY,
    pitch_index TINYINT            NOT NULL,
    length      DOUBLE             NOT NULL,
    orientation cardinal_direction NOT NULL,
    anchor      VARCHAR(100)       NOT NULL,
    rock_type   VARCHAR(100)       NOT NULL,
    route_id    BIGINT             NOT NULL,

    CONSTRAINT route_pitch_index_unique UNIQUE (pitch_index, route_id)
);

CREATE TABLE IF NOT EXISTS restrictions
(
    id          IDENTITY PRIMARY KEY,
    description VARCHAR(500) NOT NULL,
    start_date  DATE         NOT NULL,
    end_date    DATE         NOT NULL,
    sector_id   BIGINT,
    route_id    BIGINT,

    CHECK (start_date <= end_date),
    CHECK (sector_id IS NOT NULL OR route_id IS NOT NULL)
);

ALTER TABLE climbers
    ADD FOREIGN KEY (max_route_id) REFERENCES routes (id) ON DELETE SET NULL;

ALTER TABLE sectors
    ADD FOREIGN KEY (school_id) REFERENCES schools (id) ON DELETE CASCADE;

ALTER TABLE routes
    ADD FOREIGN KEY (sector_id) REFERENCES sectors (id) ON DELETE CASCADE;
ALTER TABLE routes
    ADD FOREIGN KEY (creator_id) REFERENCES climbers (id);

ALTER TABLE route_pitch
    ADD FOREIGN KEY (route_id) REFERENCES routes (id) ON DELETE CASCADE;

ALTER TABLE restrictions
    ADD FOREIGN KEY (route_id) REFERENCES routes (id) ON DELETE CASCADE;
ALTER TABLE restrictions
    ADD FOREIGN KEY (sector_id) REFERENCES sectors (id) ON DELETE CASCADE;
