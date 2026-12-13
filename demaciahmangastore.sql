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