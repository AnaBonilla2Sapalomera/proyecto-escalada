-- 1. Escaladores
INSERT INTO climbers (full_name, nickname, birth_date, preferred_style)
VALUES ('Alex Honnold', 'Free Soloist', '1985-08-17', 'trad'),
       ('Adam Ondra', 'Silence Master', '1993-02-05', 'sport'),
       ('Janja Garnbret', 'The GOAT', '1999-03-12', 'sport'),
       ('Conrad Anker', 'Alpine Legend', '1962-11-27', 'ice'),
       ('Lynn Hill', 'The Trailblazer', '1961-01-03', 'trad'),
       ('Wolfgang Güllich', 'Action Directe', '1960-10-24', 'sport'),
       ('Sasha DiGiulian', 'The Boulder', '1992-10-23', 'sport');

-- 2. Escuelas
INSERT INTO schools (name, location, access_instructions, popularity)
VALUES ('Siurana', 'Tarragona, España', 'Seguir la T-322 desde Cornudella de Montsant.', 1),
       ('Rodellar', 'Huesca, España', 'Desde Huesca por la N-240 dirección Barbastro.', 2),
       ('Yosemite', 'California, USA', 'Acceso por la CA-120 West hasta Yosemite Valley.', 0),
       ('Chulilla', 'Valencia, España', 'CV-394 hasta el parking del Cañón.', 2),
       ('Riglos', 'Huesca, España', 'Desde Ayerbe por la A-132.', 1);

-- 3. Sectores
INSERT INTO sectors (name, latitude, longitude, access_instructions, popularity, terrain_type, school_id)
VALUES ('Siuranella Central', 41.2581, 0.9324, 'Camino evidente desde el parking del pueblo.', 2, 'rock', 1),
       ('El Delfín', 42.2811, -0.0789, 'Descenso por sendero empinado desde el pueblo.', 0, 'rock', 2),
       ('El Capitan', 37.7339, -119.6377, 'Aproximación corta desde el parking de la base.', 1, 'rock', 3),
       ('Muro de las Lamentaciones', 39.6542, -0.8711, 'Senda fluvial desde el pueblo.', 1, 'rock', 4),
       ('El Pisón', 42.3512, -0.7245, 'Aproximación directa desde el parking del pueblo.', 2, 'rock', 5);

-- 4. Vías
INSERT INTO routes (name, route_type, difficulty, status, reopening_date, sector_id, creator_id)
VALUES ('La Rambla', 'sport', '9a+', 'suitable', NULL, 1, 2),
       ('Welcome to Tijuana', 'sport', '8c', 'suitable', NULL, 2, 3),
       ('The Nose', 'trad', '8a', 'suitable', NULL, 3, 1),
       ('Vía en Mantenimiento', 'sport', '6a', 'construction', '2024-12-01', 1, 4),
       ('Luz de Gas', 'sport', '7c+', 'suitable', NULL, 4, 5),
       ('Proyecto Futuro I', 'sport', '8b', 'construction', '2026-08-15', 4, 6),
       ('Mantenimiento Invernal', 'trad', '6a+', 'construction', '2027-01-10', 5, 7),
       ('Casi Lista', 'sport', '7a', 'construction', '2026-05-30', 5, 5);

-- 5. Largos
INSERT INTO route_pitch (pitch_index, length, orientation, anchor, rock_type, route_id)
VALUES (1, 40.0, 'southwest', 'M10 Bolts', 'Limestone', 1),          -- La Rambla
       (1, 35.0, 'south', 'Chemical Bolts', 'Limestone', 2),         -- Welcome to Tijuana
       (1, 50.0, 'southeast', 'Gear/Bolts', 'Granite', 3),           -- The Nose (Largo 1)
       (2, 45.0, 'east', 'Gear', 'Granite', 3),                      -- The Nose (Largo 2)
       (1, 35.0, 'south', 'Chemical Bolts', 'Limestone', 5),         -- Luz de Gas
       (1, 20.0, 'southeast', 'M10 Bolts', 'Limestone', 6),          -- Proyecto Futuro I
       (1, 120.0, 'west', 'Pitons/Bolts', 'Conglomerate', 7),        -- Mantenimiento Invernal
       (1, 30.0, 'northwest', 'Stainless Bolts', 'Conglomerate', 8); -- Casi Lista

-- 6. Restricciones de Sector
INSERT INTO restrictions (description, start_date, end_date, sector_id)
VALUES ('Restricción por nidificación de aves rapaces.', '2024-03-01', '2024-06-30', 1),
       ('Restricción por nidificación anual.', '2027-02-01', '2027-06-15', 4);

-- 7. Restricciones de Vía
INSERT INTO restrictions (description, start_date, end_date, route_id)
VALUES ('Equipamiento antiguo, re-equipando primera chapa.', '2024-05-01', '2024-05-20', 4),
       ('Limpieza de bloques sueltos.', '2026-06-01', '2026-06-05', 5);

-- 8. Vía máxima alcanzada
UPDATE climbers SET max_route_id = 3 WHERE id = 1;
UPDATE climbers SET max_route_id = 1 WHERE id = 2;
UPDATE climbers SET max_route_id = 3 WHERE id = 4;
UPDATE climbers SET max_route_id = 1 WHERE id = 6;
UPDATE climbers SET max_route_id = 5 WHERE id = 7;
