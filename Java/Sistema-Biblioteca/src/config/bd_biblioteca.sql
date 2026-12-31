CREATE OR REPLACE FUNCTION fn_listar_prestamos_detalle()
RETURNS TABLE (
    id_prestamo INT,
    codigo_prestamo VARCHAR,
    titulo_libro VARCHAR,
    lector VARCHAR,
    fecha_prestamo DATE,
    fecha_devolucion_estimada DATE,
    estado VARCHAR
) AS $$
BEGIN
    RETURN QUERY
    SELECT 
        p.id_prestamo,
        p.codigo_prestamo,
        l.titulo,
        p.lector,
        p.fecha_prestamo,
        p.fecha_devolucion_estimada,
        p.estado
    FROM prestamos p
    INNER JOIN libros l ON p.id_libro = l.id_libro
    ORDER BY p.id_prestamo DESC;
END;
$$ LANGUAGE plpgsql;
