CREATE TABLE turnos (
    id_turno SERIAL PRIMARY KEY,
    codigo VARCHAR(10) UNIQUE NOT NULL,
    cliente VARCHAR(100) NOT NULL,
    servicio VARCHAR(60) NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'PENDIENTE',
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE OR REPLACE FUNCTION fn_generar_codigo_turno()
RETURNS TRIGGER AS $$
BEGIN
    IF NEW.codigo IS NULL OR NEW.codigo = '' THEN
        NEW.codigo := 'T-' || LPAD(nextval(pg_get_serial_sequence('turnos', 'id_turno'))::TEXT, 3, '0');
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
