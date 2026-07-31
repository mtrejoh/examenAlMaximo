SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='TRADITIONAL,ALLOW_INVALID_DATES';

-- Base de datos de productos
DROP DATABASE IF EXISTS dbproductos;
CREATE DATABASE dbproductos CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE dbproductos;

-- Informacion de tipos de producto
DROP TABLE IF EXISTS tbtpproductos;
CREATE TABLE tbtpproductos (
  idtpproducto INT UNSIGNED NOT NULL AUTO_INCREMENT,
  nombre varchar(40) NOT NULL unique,
  descripcion text,
  activo tinyint default 1,
  PRIMARY KEY (idtpproducto)
) ENGINE=INNODB;

-- Informacion de provedores
DROP TABLE IF EXISTS tbprovedores; 
CREATE TABLE tbprovedores (
  idprovedor bigint NOT NULL AUTO_INCREMENT,
  nombre varchar(80) NOT NULL,
  descripcion text,
  PRIMARY KEY (idprovedor)
) ENGINE=INNODB;

-- Informacion de productos
DROP TABLE IF EXISTS tbproductos;
CREATE TABLE tbproductos (
  idproducto bigint NOT NULL AUTO_INCREMENT,
  idtpproducto int UNSIGNED NOT NULL,
  cveproducto varchar(10) NOT NULL UNIQUE,
  producto varchar(80) NOT NULL,
  precio decimal(8, 2) NOT NULL DEFAULT 0.00,
  activo tinyint DEFAULT 1,
  PRIMARY KEY (idproducto),
  CONSTRAINT tpproductos_productos_fk1 FOREIGN KEY (idtpproducto)
    REFERENCES tbtpproductos (idtpproducto) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- Informacion de provedores de productos
DROP TABLE IF EXISTS tbprodprovedor;
CREATE TABLE tbprodprovedor (
  idtpprodprovedor bigint NOT NULL AUTO_INCREMENT,
  idproducto bigint not null,
  idprovedor bigint not null,
  cveproducto varchar(10) not null UNIQUE,
  precio decimal(8, 2) NOT NULL DEFAULT 0.00,
  activo tinyint default 1,
  PRIMARY KEY (idtpprodprovedor),
  CONSTRAINT productos_prodprovedor_fk1 FOREIGN KEY (idproducto)
    REFERENCES tbproductos (idproducto) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT provedores_prodprovedor_fk1 FOREIGN KEY (idprovedor)
    REFERENCES tbprovedores (idprovedor) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=INNODB;

SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;