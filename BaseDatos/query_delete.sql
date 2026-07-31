-- ----------------------------------------------------------
-- Querys para Altas / Actualizaciones
-- ----------------------------------------------------------

-- INSERT de Tipos de Productos
DROP PROCEDURE IF EXISTS del_tpproductos;
CREATE PROCEDURE del_tpproductos(pId bigint)
BEGIN
    delete from tbtpproductos
    WHERE idtpproducto = pId;
END;


-- ----------------------------------------------------------
-- INSERT de Proveedores
DROP PROCEDURE IF EXISTS del_provedores;
CREATE PROCEDURE del_provedores(pId bigint)
BEGIN
    delete from tbprovedores
    WHERE idprovedor = pId;
END;


-- ----------------------------------------------------------
-- INSERT de Productos
DROP PROCEDURE IF EXISTS del_productos;
CREATE PROCEDURE del_productos(pId bigint)
BEGIN
    delete from tbproductos
    WHERE idproducto = pId;
END;

-- ----------------------------------------------------------
-- INSERT de Productos de Proveedor
DROP PROCEDURE IF EXISTS del_prodprovedor;
CREATE PROCEDURE del_prodprovedor(pId bigint)
BEGIN
    delete from tbprodprovedor
    WHERE idtpprodprovedor = pId;
END;
