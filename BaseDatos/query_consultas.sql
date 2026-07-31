-- ----------------------------------------------------------
-- Querys para Consultas
-- ----------------------------------------------------------

-- Consulta de Tipos de Productos
DROP PROCEDURE IF EXISTS get_tpproductos;

CREATE PROCEDURE get_tpproductos(pId INT, pNombre varchar(40), pActivo tinyint)
BEGIN
    SELECT idtpproducto as id, nombre, descripcion, activo
    FROM tbtpproductos
    WHERE (pId=0 OR idtpproducto = pId)
        AND (pNombre=0 OR nombre LIKE CONCAT('%', pNombre ,'%'))
        AND (pActivo=0 OR activo = pActivo);
END;


-- Consulta de Productos
DROP PROCEDURE IF EXISTS get_productos;

CREATE PROCEDURE get_productos(pId INT, pclave varchar(10), pNombre varchar(40), 
    pTipo varchar(40), pActivo tinyint)
BEGIN
    SELECT t.idproducto as id, t1.idtpproducto as idtipo, t.cveproducto, t.producto, t1.nombre as tipo, 
        t.precio, t.activo
    FROM tbproductos t 
    INNER JOIN tbtpproductos t1 ON t1.idtpproducto = t.idtpproducto
    WHERE (pId=0 OR t.idproducto = pId)
        AND (LENGTH(pNombre)=0 OR t.producto LIKE CONCAT('%', pNombre ,'%'))
        AND (LENGTH(pclave)=0 OR t.cveproducto LIKE CONCAT('%', pclave ,'%'))
        AND (LENGTH(pTipo)=0 OR t1.nombre LIKE CONCAT('%', pTipo ,'%'))
        AND (pActivo=0 OR t.activo = pActivo);
END;


-- Consulta de provedores
DROP PROCEDURE IF EXISTS get_provedores;

CREATE PROCEDURE get_provedores(pId INT, pNombre varchar(40), pActivo tinyint)
BEGIN
    SELECT idprovedor as id, nombre, descripcion
    FROM tbprovedores
    WHERE (pId=0 OR idprovedor = pId)
        AND (pNombre=0 OR nombre LIKE CONCAT('%', pNombre ,'%'));
END;


-- Consulta de Productos de los proveedores
DROP PROCEDURE IF EXISTS get_prodprov;

CREATE PROCEDURE get_prodprov(pId INT, pIdprod bigint, pclave varchar(10), pNombre varchar(40), 
    ptpprod varchar(40), pActivo tinyint)
BEGIN
    select t.idtpprodprovedor as id, t3.idprovedor as proveedor, t2.nombre as nomproducto,
        t3.nombre  as nomproveedor, t2.idproducto as producto, t.cveproducto, t.precio, 
        t.activo
    from tbprodprovedor t 
    inner join tbproductos t2  on t2.idproducto = t.idproducto
    inner join tbprovedores t3 on t3.idprovedor = t.idprovedor
    inner join tbtpproductos t4 on t4.idtpproducto = t2.idtpproducto
    WHERE (pId=0 OR t.idprovedor = pId)
        AND (pIdprod=0 OR t2.idproducto = pIdprod)
        AND (LENGTH(pNombre)=0 OR t2.producto LIKE CONCAT('%', pNombre ,'%'))
        AND (LENGTH(pclave)=0 OR t2.cveproducto LIKE CONCAT('%', pclave ,'%'))
        AND (LENGTH(ptpprod)=0 OR t4.idtpproducto LIKE CONCAT('%', ptpprod ,'%'))
        AND (pActivo=0 OR t.activo = pActivo);
END;

