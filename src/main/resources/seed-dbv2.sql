-- 1. Escaladores
INSERT INTO climbers (full_name, nickname, birth_date, preferred_style)
VALUES ('Lynn Hill', 'The Trailblazer', '1961-01-03', 'trad'),
       ('Wolfgang Güllich', 'Action Directe', '1960-10-24', 'sport'),
       ('Sasha DiGiulian', 'The Boulder', '1992-10-23', 'sport');

-- 2. Escuelas
INSERT INTO schools (name, location, access_instructions, popularity)
VALUES ('Chulilla', 'Valencia, España', 'CV-394 hasta el parking del Cañón.', 2),
       ('Riglos', 'Huesca, España', 'Desde Ayerbe por la A-132.', 1);

-- 3. Sectores
INSERT INTO sectors (name, latitude, longitude, access_instructions, popularity, terrain_type, school_id)
VALUES ('Muro de las Lamentaciones', 39.6542, -0.8711, 'Senda fluvial desde el pueblo.', 1, 'rock',
        (SELECT id FROM schools WHERE name = 'Chulilla')),
       ('El Pisón', 42.3512, -0.7245, 'Aproximación directa desde el parking del pueblo.', 2, 'rock',
        (SELECT id FROM schools WHERE name = 'Riglos'));

-- 4. Vías (Con fechas de reapertura futuras al 11-05-2026)
INSERT INTO routes (name, route_type, difficulty, status, reopening_date, sector_id, creator_id)
VALUES
    ('Luz de Gas', 'sport', '7c+', 'suitable', NULL,
     (SELECT id FROM sectors WHERE name = 'Muro de las Lamentaciones' LIMIT 1),
     (SELECT id FROM climbers WHERE nickname = 'The Trailblazer' LIMIT 1)),

    ('Proyecto Futuro I', 'sport', '8b', 'construction', '2026-08-15',
     (SELECT id FROM sectors WHERE name = 'Muro de las Lamentaciones' LIMIT 1),
     (SELECT id FROM climbers WHERE nickname = 'Action Directe' LIMIT 1)),

    ('Mantenimiento Invernal', 'trad', '6a+', 'construction', '2027-01-10',
     (SELECT id FROM sectors WHERE name = 'El Pisón' LIMIT 1),
     (SELECT id FROM climbers WHERE nickname = 'The Boulder' LIMIT 1)),

    ('Casi Lista', 'sport', '7a', 'construction', '2026-05-30',
     (SELECT id FROM sectors WHERE name = 'El Pisón' LIMIT 1),
     (SELECT id FROM climbers WHERE nickname = 'The Trailblazer' LIMIT 1));

-- 5. Largos
INSERT INTO route_pitch (pitch_index, length, orientation, anchor, rock_type, route_id)
VALUES
    (1, 35.0, 'south', 'Chemical Bolts', 'Limestone', (SELECT id FROM routes WHERE name = 'Luz de Gas' LIMIT 1)),
    (1, 20.0, 'southeast', 'M10 Bolts', 'Limestone', (SELECT id FROM routes WHERE name = 'Proyecto Futuro I' LIMIT 1)),
    (1, 120.0, 'west', 'Pitons/Bolts', 'Conglomerate', (SELECT id FROM routes WHERE name = 'Mantenimiento Invernal' LIMIT 1)),
    (1, 30.0, 'northwest', 'Stainless Bolts', 'Conglomerate', (SELECT id FROM routes WHERE name = 'Casi Lista' LIMIT 1));

-- 6. Restricciones de Sector
INSERT INTO sector_restrictions (description, start_date, end_date, sector_id)
VALUES ('Restricción por nidificación anual.', '2027-02-01', '2027-06-15',
        (SELECT id FROM sectors WHERE name = 'Muro de las Lamentaciones' LIMIT 1));

-- 7. Restricciones de Vía
INSERT INTO route_restrictions (description, start_date, end_date, route_id)
VALUES ('Limpieza de bloques sueltos.', '2026-06-01', '2026-06-05',
        (SELECT id FROM routes WHERE name = 'Luz de Gas' LIMIT 1));