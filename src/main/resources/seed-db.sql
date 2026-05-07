-- 1. Inserción de Escaladores (Climbers)
INSERT INTO climbers (full_name, nickname, birth_date, preferred_style)
VALUES ('Alex Honnold', 'Free Soloist', '1985-08-17', 'trad'),
       ('Adam Ondra', 'Silence Master', '1993-02-05', 'sport'),
       ('Janja Garnbret', 'The GOAT', '1999-03-12', 'sport'),
       ('Conrad Anker', 'Alpine Legend', '1962-11-27', 'ice');

-- 2. Inserción de Escuelas (Schools)
INSERT INTO schools (name, location, access_instructions, popularity)
VALUES ('Siurana', 'Tarragona, España', 'Seguir la T-322 desde Cornudella de Montsant.', 1),
       ('Rodellar', 'Huesca, España', 'Desde Huesca por la N-240 dirección Barbastro.', 2),
       ('Yosemite', 'California, USA', 'Acceso por la CA-120 West hasta Yosemite Valley.', 0);

-- 3. Inserción de Sectores (Sectors)
INSERT INTO sectors (name, latitude, longitude, access_instructions, popularity, terrain_type, school_id)
VALUES ('Siuranella Central', 41.2581, 0.9324, 'Camino evidente desde el parking del pueblo.', 2, 'rock', 1),
       ('El Delfín', 42.2811, -0.0789, 'Descenso por sendero empinado desde el pueblo.', 0, 'rock', 2),
       ('El Capitan', 37.7339, -119.6377, 'Aproximación corta desde el parking de la base.', 1, 'rock', 3);

-- 4. Inserción de Restricciones de Sector (Sector Restrictions)
INSERT INTO sector_restrictions (description, start_date, end_date, sector_id)
VALUES ('Restricción por nidificación de aves rapaces.', '2024-03-01', '2024-06-30', 1);

-- 5. Inserción de Vías (Routes)
-- Nota: La dificultad cumple con el REGEXP ^\d[abc]?\+?$ (ej. 7b, 8a+, 9c)
INSERT INTO routes (name, route_type, difficulty, status, reopening_date, sector_id, creator_id)
VALUES ('La Rambla', 'sport', '9a+', 'suitable', NULL, 1, 2),
       ('Welcome to Tijuana', 'sport', '8c', 'suitable', NULL, 2, 3),
       ('The Nose', 'trad', '8a', 'suitable', NULL, 3, 1),
       ('Vía en Mantenimiento', 'sport', '6a', 'construction', '2024-12-01', 1, 4);

-- 6. Inserción de Largos (Route Pitches)
INSERT INTO route_pitch (pitch_index, length, orientation, anchor, rock_type, route_id)
VALUES (1, 40.0, 'southwest', 'M10 Bolts', 'Limestone', 1),     -- La Rambla
       (1, 35.0, 'south', 'Chemical Bolts', 'Limestone', 2), -- Welcome to Tijuana
       (1, 50.0, 'southeast', 'Gear/Bolts', 'Granite', 3),      -- The Nose (Largo 1)
       (2, 45.0, 'east', 'Gear', 'Granite', 3);
-- The Nose (Largo 2)

-- 7. Inserción de Restricciones de Vía (Route Restrictions)
INSERT INTO route_restrictions (description, start_date, end_date, route_id)
VALUES ('Equipamiento antiguo, re-equipando primera chapa.', '2024-05-01', '2024-05-20', 4);
