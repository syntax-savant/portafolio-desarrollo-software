CREATE TABLE categorias (
    id_categoria SERIAL PRIMARY KEY,
    nombre VARCHAR(30) UNIQUE NOT NULL
        CHECK (nombre IN ('PERSONAL', 'TRABAJO', 'ESTUDIO', 'FAMILIA')),
    descripcion VARCHAR(100)
);

CREATE TABLE contactos (
    id_contacto SERIAL PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL,
    apellido VARCHAR(80) NOT NULL,
    telefono VARCHAR(20) UNIQUE NOT NULL,
    correo VARCHAR(100),
    id_categoria INT NOT NULL DEFAULT 1,
    favorito BOOLEAN NOT NULL DEFAULT FALSE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_contacto_categoria
        FOREIGN KEY (id_categoria)
        REFERENCES categorias(id_categoria)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

CREATE INDEX idx_contactos_nombre ON contactos (nombre, apellido);

INSERT INTO categorias (nombre, descripcion) VALUES
('PERSONAL', 'Contactos personales y amistades'),
('TRABAJO', 'Companeros de oficina, clientes y proveedores'),
('ESTUDIO', 'Companeros de universidad, docentes y grupos'),
('FAMILIA', 'Familiares directos y cercanos');

CREATE OR REPLACE FUNCTION fn_listar_contactos_detalle()
RETURNS TABLE (
    id_contacto INT,
    nombre VARCHAR,
    apellido VARCHAR,
    telefono VARCHAR,
    correo VARCHAR,
    categoria VARCHAR,
    favorito BOOLEAN
) AS $$
BEGIN
    RETURN QUERY
    SELECT 
        c.id_contacto,
        c.nombre,
        c.apellido,
        c.telefono,
        c.correo,
        cat.nombre AS categoria,
        c.favorito
    FROM contactos c
    INNER JOIN categorias cat ON c.id_categoria = cat.id_categoria
    ORDER BY c.favorito DESC, c.nombre ASC;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_resumen_por_categoria()
RETURNS TABLE (
    categoria_nombre VARCHAR,
    total_contactos BIGINT,
    total_favoritos BIGINT
) AS $$
DECLARE
    reg_cat RECORD;
    cur_categorias CURSOR FOR 
        SELECT id_categoria, nombre FROM categorias ORDER BY id_categoria;
BEGIN
    OPEN cur_categorias;
    LOOP
        FETCH cur_categorias INTO reg_cat;
        EXIT WHEN NOT FOUND;

        categoria_nombre := reg_cat.nombre;

        SELECT 
            COUNT(c.id_contacto),
            COUNT(CASE WHEN c.favorito = TRUE THEN 1 END)
        INTO total_contactos, total_favoritos
        FROM categorias cat
        LEFT JOIN contactos c ON cat.id_categoria = c.id_categoria
        WHERE cat.id_categoria = reg_cat.id_categoria;

        RETURN NEXT;
    END LOOP;
    CLOSE cur_categorias;
END;
$$ LANGUAGE plpgsql;
