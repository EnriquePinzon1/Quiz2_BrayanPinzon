CREATE TABLE cliente (
    id_cliente NUMBER PRIMARY KEY,
    nombre VARCHAR2(50) NOT NULL,
    apellido VARCHAR2(50) NOT NULL,
    telefono VARCHAR2(20),
    correo VARCHAR2(100)
);

CREATE TABLE servicios (
    id_servicio NUMBER PRIMARY KEY,
    nombre_servicio VARCHAR2(100) NOT NULL,
    descripcion VARCHAR2(200),
    precio NUMBER(10,2),
    id_cliente NUMBER,
    CONSTRAINT fk_cliente_servicio
        FOREIGN KEY (id_cliente)
        REFERENCES cliente(id_cliente)
);