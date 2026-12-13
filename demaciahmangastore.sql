DROP DATABASE IF EXISTS demaciahmangastore;
CREATE DATABASE demaciahmangastore CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE demaciahmangastore;

CREATE TABLE tipo_libro (
    id_tipo      INT          NOT NULL,
    descripcion  VARCHAR(20)  NOT NULL,
    CONSTRAINT pk_tipo_libro PRIMARY KEY (id_tipo),
    CONSTRAINT uq_tipo_libro_descripcion UNIQUE (descripcion)
);


CREATE TABLE estado_libro (
    id_estado    INT          NOT NULL,
    descripcion  VARCHAR(20)  NOT NULL,
    CONSTRAINT pk_estado_libro PRIMARY KEY (id_estado),
    CONSTRAINT uq_estado_libro_descripcion UNIQUE (descripcion)
);


CREATE TABLE editorial (
    rut       VARCHAR(10)   NOT NULL,
    nombre    VARCHAR(100)  NOT NULL,
    telefono  CHAR(9)       NOT NULL,
    correo    VARCHAR(100)  NOT NULL,
    CONSTRAINT pk_editorial PRIMARY KEY (rut),
    CONSTRAINT ck_editorial_rut CHECK (rut REGEXP '^[0-9]{7,8}-[1-9K]$'),
    CONSTRAINT ck_editorial_telefono CHECK (telefono REGEXP '^[0-9]{9}$'),
    CONSTRAINT ck_editorial_correo CHECK (correo LIKE '%_@_%._%')
);


CREATE TABLE libro (
    id             INT           NOT NULL AUTO_INCREMENT,
    id_tipo        INT           NOT NULL,
    codigo         VARCHAR(8)    NOT NULL,
    titulo         VARCHAR(100)  NOT NULL,
    autor          VARCHAR(50)   NOT NULL,
    paginas        INT           NOT NULL,
    tomo           INT           NOT NULL,
    id_estado      INT           NOT NULL DEFAULT 1,
    rut_editorial  VARCHAR(10)   NOT NULL,
    demografia     VARCHAR(10)   NULL,
    genero         VARCHAR(10)   NULL,
    franquicia     VARCHAR(15)   NULL,
    tipo_edicion   VARCHAR(15)   NULL,
    CONSTRAINT pk_libro PRIMARY KEY (id),
    CONSTRAINT uq_libro_codigo UNIQUE (codigo),
    CONSTRAINT fk_libro_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_libro (id_tipo),
    CONSTRAINT fk_libro_estado FOREIGN KEY (id_estado) REFERENCES estado_libro (id_estado),
    CONSTRAINT fk_libro_editorial FOREIGN KEY (rut_editorial) REFERENCES editorial (rut),
    CONSTRAINT ck_libro_titulo CHECK (CHAR_LENGTH(titulo) BETWEEN 3 AND 100),
    CONSTRAINT ck_libro_autor CHECK (CHAR_LENGTH(autor) BETWEEN 2 AND 50),
    CONSTRAINT ck_libro_paginas CHECK (paginas BETWEEN 100 AND 600),
    CONSTRAINT ck_libro_tomo CHECK (tomo BETWEEN 1 AND 100),
    CONSTRAINT ck_libro_codigo CHECK (
        (id_tipo = 1 AND codigo REGEXP '^MNG-[0-9]{4}$')
        OR (id_tipo = 2 AND codigo REGEXP '^CMC-[0-9]{4}$')),
    CONSTRAINT ck_libro_manga CHECK (
        id_tipo <> 1
        OR (demografia IN ('Shonen', 'Shojo', 'Seinen', 'Josei')
            AND genero IN ('Romance', 'Drama', 'Peleas', 'Deportes', 'Fantasía')
            AND franquicia IS NULL AND tipo_edicion IS NULL)),
    CONSTRAINT ck_libro_comic CHECK (
        id_tipo <> 2
        OR (franquicia IN ('DC', 'Marvel', 'Image', 'Dark Horse')
            AND tipo_edicion IN ('Estándar', 'Coleccionista', 'Limitada')
            AND demografia IS NULL AND genero IS NULL))
);


INSERT INTO tipo_libro (id_tipo, descripcion) VALUES (1, 'Manga');
INSERT INTO tipo_libro (id_tipo, descripcion) VALUES (2, 'Cómic');

INSERT INTO estado_libro (id_estado, descripcion) VALUES (1, 'Solicitado');
INSERT INTO estado_libro (id_estado, descripcion) VALUES (2, 'En tránsito');
INSERT INTO estado_libro (id_estado, descripcion) VALUES (3, 'En bodega');
INSERT INTO estado_libro (id_estado, descripcion) VALUES (4, 'Vendido');


INSERT INTO editorial (rut, nombre, telefono, correo)
VALUES ('76123450-1', 'Editorial Norte Claro', '912345678', 'contacto@norteclaro.example.com');
INSERT INTO editorial (rut, nombre, telefono, correo)
VALUES ('77654321-7', 'Ediciones Cordillera Gráfica', '923456789', 'ventas@cordilleragrafica.example.com');
INSERT INTO editorial (rut, nombre, telefono, correo)
VALUES ('78901234-2', 'Distribuidora Fénix Austral', '934567890', 'pedidos@fenixaustral.example.com');


INSERT INTO libro (id_tipo, codigo, titulo, autor, paginas, tomo, id_estado, rut_editorial, demografia, genero, franquicia, tipo_edicion)
VALUES (1, 'MNG-0001', 'La Espada del Alba', 'Kenji Aoyama', 192, 1, 3, '76123450-1', 'Shonen', 'Peleas', NULL, NULL);
INSERT INTO libro (id_tipo, codigo, titulo, autor, paginas, tomo, id_estado, rut_editorial, demografia, genero, franquicia, tipo_edicion)
VALUES (1, 'MNG-0002', 'Jardín de Cerezos Nocturnos', 'Mika Tachibana', 224, 3, 1, '76123450-1', 'Shojo', 'Romance', NULL, NULL);
INSERT INTO libro (id_tipo, codigo, titulo, autor, paginas, tomo, id_estado, rut_editorial, demografia, genero, franquicia, tipo_edicion)
VALUES (1, 'MNG-0003', 'Ceniza y Acero', 'Ryota Kuroda', 300, 2, 3, '77654321-7', 'Seinen', 'Drama', NULL, NULL);
INSERT INTO libro (id_tipo, codigo, titulo, autor, paginas, tomo, id_estado, rut_editorial, demografia, genero, franquicia, tipo_edicion)
VALUES (1, 'MNG-0004', 'Cancha Dorada', 'Haruka Mizuno', 160, 5, 2, '78901234-2', 'Josei', 'Deportes', NULL, NULL);
INSERT INTO libro (id_tipo, codigo, titulo, autor, paginas, tomo, id_estado, rut_editorial, demografia, genero, franquicia, tipo_edicion)
VALUES (2, 'CMC-0001', 'Guardianes del Crepúsculo', 'Daniel Ferrer', 120, 1, 3, '77654321-7', NULL, NULL, 'DC', 'Estándar');
INSERT INTO libro (id_tipo, codigo, titulo, autor, paginas, tomo, id_estado, rut_editorial, demografia, genero, franquicia, tipo_edicion)
VALUES (2, 'CMC-0002', 'Legado de Hierro', 'Laura Quintana', 148, 2, 4, '78901234-2', NULL, NULL, 'Marvel', 'Coleccionista'); 
