-- ----------------------------------------------------------
-- Querys para Altas / Actualizaciones
-- ----------------------------------------------------------

-- INSERT de Tipos de Productos
DROP PROCEDURE IF EXISTS add_tpproductos;
CREATE PROCEDURE add_tpproductos(pNombre varchar(40), pDescripcion text, pActivo tinyint)
BEGIN
    insert into tbtpproductos (nombre, descripcion, activo)
    VALUES(pNombre, pDescripcion, pActivo);
END;


-- UPDATE de Tipos de Productos
DROP PROCEDURE IF EXISTS upd_tpproductos;
CREATE PROCEDURE upd_tpproductos(pId bigint, pNombre varchar(40), 
    pDescripcion text, pActivo tinyint)
BEGIN
    UPDATE tbtpproductos SET 
        nombre=IFNULL(NULLIF(pNombre, ''), nombre), 
        descripcion=IFNULL(NULLIF(pDescripcion, ''), descripcion),
        activo= pActivo
    WHERE idtpproducto = pId;
END;


-- ----------------------------------------------------------
-- INSERT de Proveedores
DROP PROCEDURE IF EXISTS add_provedores;
CREATE PROCEDURE add_provedores(pNombre varchar(40), pDescripcion text)
BEGIN
    insert into tbprovedores (nombre, descripcion)
    VALUES(pNombre, pDescripcion);
END;


-- UPDATE de Proveedores
DROP PROCEDURE IF EXISTS upd_provedores;
CREATE PROCEDURE upd_provedores(pId bigint, pNombre varchar(40), pDescripcion text)
BEGIN
    UPDATE tbprovedores SET 
        nombre=IFNULL(NULLIF(pNombre, ''), nombre), 
        descripcion=IFNULL(NULLIF(pDescripcion, ''), descripcion)
    WHERE idprovedor = pId;
END;





-- ----------------------------------------------------------
-- INSERT de Productos
DROP PROCEDURE IF EXISTS add_productos;
CREATE PROCEDURE add_productos(ptpprod int, pClave varchar(10), pproducto varchar(80), 
    pprecio decimal(8, 2), pActivo tinyint)
BEGIN
    insert into tbproductos (idtpproducto, cveproducto, producto, precio, activo)
    VALUES(ptpprod, pClave, pproducto, pprecio, pActivo);
END;


-- UPDATE de Productos
DROP PROCEDURE IF EXISTS upd_productos;
CREATE PROCEDURE upd_productos(pId bigint, ptpprod int, pClave varchar(10), 
    pproducto varchar(80), pprecio decimal(8, 2), pActivo tinyint)
BEGIN
    UPDATE tbproductos SET 
        idtpproducto = IFNULL(ptpprod, idtpproducto),
        cveproducto  = IFNULL(NULLIF(TRIM(pClave), ''), cveproducto), 
        producto     = IFNULL(NULLIF(TRIM(pproducto), ''), producto),
        precio       = IFNULL(pprecio, precio),
        activo       = IFNULL(pActivo, activo)
    WHERE idproducto = pId;
END;

-- ----------------------------------------------------------
-- INSERT de Productos de Proveedor
DROP PROCEDURE IF EXISTS add_prodprovedor;
CREATE PROCEDURE add_prodprovedor(pproducto bigint, pprovedor bigint, 
    pclave varchar(10), pprecio decimal(8, 2), pActivo tinyint)
BEGIN
    insert into tbprodprovedor (idproducto, idprovedor, cveproducto, precio, activo)
    VALUES(pproducto, pprovedor, pclave, pprecio, pActivo);
END;


-- UPDATE de Productos de Proveedor
DROP PROCEDURE IF EXISTS upd_prodprovedor;
CREATE PROCEDURE upd_prodprovedor(pId bigint, pproducto bigint, pprovedor bigint, 
    pclave varchar(10), pprecio decimal(8, 2), pActivo tinyint)
BEGIN
    UPDATE tbprodprovedor SET 
        idproducto = IFNULL(pproducto, idproducto), 
        idprovedor = IFNULL(pprovedor, idprovedor), 
        cveproducto = IFNULL(NULLIF(pclave, ''), cveproducto), 
        precio       = IFNULL(pprecio, precio),
        activo = pActivo
    WHERE idtpprodprovedor = pId;
END;
