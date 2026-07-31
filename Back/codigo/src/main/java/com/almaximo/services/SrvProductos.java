package com.almaximo.services;

import java.math.BigInteger;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.almaximo.bean.BeanProductos;
import com.almaximo.utils.ConvDatos;


/**
 * Clase generada para Class SrvProductos.
 *
 * @author familia
 * @modifico familia
 */
@Repository
public class SrvProductos {
	/** Declaracion de la Constante LOG. */
	private static final Logger LOG = LoggerFactory.getLogger(SrvProductos.class);
	
	/** Declaracion de variable jdbc template. */
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	
	/**
	 * Obtiene el listado de productos.
	 *
	 * @return el productos
	 */
	public List<BeanProductos> getProductos() {
		String sql = "call get_productos(0, '', '', '', 0);";
		LOG.info("Obtenemos los datos del Producto");
		return jdbcTemplate.query(sql, (rs, rowNum) -> {
			BeanProductos beanData = new BeanProductos();
			beanData.setId( ConvDatos.getBg(rs.getString("id")) );
			beanData.setIdtipo(ConvDatos.getInt(rs.getString("idtipo")));
			beanData.setClave(rs.getString("cveproducto"));
			beanData.setProducto(rs.getString("producto"));
			beanData.setTipo(rs.getString("tipo"));
			beanData.setPrecio( ConvDatos.getDouble(rs.getString("precio")) );
			beanData.setActivo( ConvDatos.getInt(rs.getString("activo")) );
	
			return beanData;
		});
	}
	
	
	public List<BeanProductos> getProductos(BeanProductos data) {
		String sql = "call get_productos(0, ?, ?, ?, ?);";
		LOG.info("Obtenemos los datos del Producto");
		
		String clave = data.getClave();
		String nombre = data.getProducto();
		int activo = data.getActivo();
		String tipo = data.getTipo();
		
		LOG.info("Inicia recoleccion de datos datos del Producto");
		return jdbcTemplate.query(sql, (rs, rowNum) -> {
			BeanProductos beanData = new BeanProductos();
			beanData.setId( ConvDatos.getBg(rs.getString("id")) );
			beanData.setIdtipo(ConvDatos.getInt(rs.getString("idtipo")));
			beanData.setClave(rs.getString("cveproducto"));
			beanData.setProducto(rs.getString("producto"));
			beanData.setTipo(rs.getString("tipo"));
			beanData.setPrecio( ConvDatos.getDouble(rs.getString("precio")) );
			beanData.setActivo( ConvDatos.getInt(rs.getString("activo")) );
	
			return beanData;
		}, clave, nombre, tipo, activo);
	}
	
	
	public int saveProductos(BeanProductos data) {
		LOG.info("Almacenamos los datos del producto -----------> ");
		String sql = "call add_productos(?, ?, ?, ?, ?);";
		
		int response = 0;
		try {
			LOG.info("Los datos son: "
					+ data.getId()
					+" --> "+ data.getTipo() 
					+" --> "+ data.getClave()
					+" --> "+ data.getProducto()
					+" --> "+ data.getPrecio()
					+" --> "+ data.getActivo());
			response = jdbcTemplate.update(sql, 
				data.getTipo(), 
				data.getClave(), 
				data.getProducto(),
				data.getPrecio(),
				data.getActivo());
		} catch (Exception e) {
			LOG.error(e.getCause().toString());
		}
		return response;
	}
	
	
	public int updProductos(BeanProductos data) {
		LOG.info("Almacenamos los datos del producto -----------> ");
		String sql = "call upd_productos(?, ?, ?, ?, ?, ?);";
		
		int response = 0;
		try {
			LOG.info("Los datos son: "
				+ data.getId()
				+" --> "+ data.getTipo() 
				+" --> "+ data.getClave()
				+" --> "+ data.getProducto()
				+" --> "+ data.getPrecio()
				+" --> "+ data.getActivo());
			response = jdbcTemplate.update(sql, 
				data.getId(),
				data.getTipo(), 
				data.getClave(), 
				data.getProducto(),
				data.getPrecio(),
				data.getActivo());
		} catch (Exception e) {
			LOG.error(e.getCause().toString());
		}
		return response;
	}
	
	
	/**
	 * ELiminacion de productos.
	 *
	 * @param data the data
	 * @return el int
	 */
	public int delProductos(BigInteger data) {
		LOG.info("Eliminamos los datos del producto -----------> ");
		String sql = "call del_productos(?);";
		
		int response = 0;
		try {
			LOG.info("Los datos son: " + data );
			response = jdbcTemplate.update(sql, data);
		} catch (Exception e) {
			LOG.error(e.getCause().toString());
		}
		return response;
	}
}
