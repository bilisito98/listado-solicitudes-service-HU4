-- users
CREATE TABLE IF NOT EXISTS usuarios (
                                        id bigserial PRIMARY KEY,
                                        nombres varchar(200),
    apellidos varchar(200),
    fecha_nacimiento varchar(50),
    direccion varchar(500),
    telefono varchar(50),
    email varchar(200) UNIQUE NOT NULL,
    salario_base numeric,
    password_hash varchar(500),
    roles varchar(200)
    );

-- solicitudes
CREATE TABLE IF NOT EXISTS solicitudes (
                                           id bigserial PRIMARY KEY,
                                           documento_identidad varchar(100),
    monto numeric,
    plazo integer,
    tipo_prestamo varchar(100),
    tasa_interes double precision,
    estado_solicitud varchar(100),
    nombre varchar(200),
    email varchar(200),
    salario_base numeric,
    monto_mensual_solicitud numeric
    );

-- seed admin user (password 123456 encoded with BCrypt example)
INSERT INTO usuarios (nombres, apellidos, email, salario_base, password_hash, roles)
VALUES ('william','vargas','wilsher987@gmail.com',0,
        '$2a$10$Dow1c.v1s3jw5S5jEwS6puvE5CdcM6QYe/6rZVfKfs6w4NByKxq3S','ROLE_ADMIN')
    ON CONFLICT (email) DO NOTHING;
