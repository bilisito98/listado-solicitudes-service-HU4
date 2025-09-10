CREATE TABLE solicitudes (
                             id BIGSERIAL PRIMARY KEY,
                             monto NUMERIC(15,2) NOT NULL,
                             plazo INT NOT NULL,
                             email VARCHAR(255) NOT NULL,
                             nombre VARCHAR(255) NOT NULL,
                             tipo_prestamo VARCHAR(100) NOT NULL,
                             tasa_interes NUMERIC(5,2) NOT NULL,
                             estado_solicitud VARCHAR(50) NOT NULL,
                             salario_base NUMERIC(15,2) NOT NULL,
                             monto_mensual_solicitud NUMERIC(15,2) NOT NULL,
                             fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                             fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
