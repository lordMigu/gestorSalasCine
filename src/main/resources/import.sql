-- 1. Insertar Salas
INSERT INTO sala_cine (nombre, estado, activo) VALUES ('Sala IMAX', 'ABIERTO', true);
INSERT INTO sala_cine (nombre, estado, activo) VALUES ('Sala VIP', 'ABIERTO', true);
INSERT INTO sala_cine (nombre, estado, activo) VALUES ('Sala 3D', 'CERRADO', true);

-- 2. Insertar Películas (Cambiamos eliminado por activo)
INSERT INTO pelicula (nombre, duracion, activo) VALUES ('Inception', 148, true);
INSERT INTO pelicula (nombre, duracion, activo) VALUES ('Titanic', 195, true);
INSERT INTO pelicula (nombre, duracion, activo) VALUES ('Avatar', 162, true);

-- 3. Tabla Intermedia (IDs 1, 2, 3...)
INSERT INTO pelicula_sala_cine (id_pelicula, id_sala_cine, fecha_inicio, fecha_fin) VALUES (1, 1, '2025-10-01', '2025-10-30');
INSERT INTO pelicula_sala_cine (id_pelicula, id_sala_cine, fecha_inicio, fecha_fin) VALUES (2, 1, '2025-10-01', '2025-10-15');
INSERT INTO pelicula_sala_cine (id_pelicula, id_sala_cine, fecha_inicio, fecha_fin) VALUES (3, 2, '2025-12-25', '2026-01-30');

-- 4. Función
CREATE OR REPLACE FUNCTION obtener_pelicula_mas_larga() RETURNS VARCHAR AS 'BEGIN RETURN (SELECT nombre FROM pelicula WHERE activo = true ORDER BY duracion DESC LIMIT 1); END;' LANGUAGE plpgsql;