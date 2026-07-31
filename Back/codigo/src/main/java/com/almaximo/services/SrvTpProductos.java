package com.almaximo.services;

import java.math.BigInteger;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.almaximo.bean.BeanDatos;
import com.almaximo.utils.ConvDatos;

@Repository
public class SrvTpProductos {
	
	/** Declaracion de la Constante LOG. */
	private static final Logger LOG = LoggerFactory.getLogger(SrvTpProductos.class);
	
	/** Declaracion de variable jdbc template. */
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	
	
	public List<BeanDatos> getTipoProductos() {
		String sql = "call get_tpproductos(0, '', 0);";
		LOG.info("Obtenemos los datos del tipo de producto");
		return jdbcTemplate.query(sql, (rs, rowNum) -> {
			BeanDatos beanData = new BeanDatos();
			beanData.setId( ConvDatos.getBg(rs.getString("id")) );
			beanData.setNombre(rs.getString("nombre"));
			beanData.setDescripcion(rs.getString("descripcion"));
			beanData.setActivo( ConvDatos.getInt(rs.getString("activo")) );
			return beanData;
		});
	}

	
	public int saveTipoProductos(BeanDatos data) {
		LOG.info("Almacenamos los datos del tipo de producto -----------> ");
		String sql = "call add_tpproductos(?, ?, ?);";
		
		int response = 0;
		try {
			response = jdbcTemplate.update(sql, 
				data.getNombre(), 
				data.getDescripcion(), 
				data.getActivo());
			
		} catch (Exception e) {
			LOG.error(e.getCause().toString());
		}
		return response;
	}
	
	
	public int updTipoProductos(BeanDatos data) {
		LOG.info("Almacenamos los datos del producto -----------> ");
		String sql = "call upd_tpproductos(?, ?, ?, ?);";
		
		int response = 0;
		try {
			LOG.info("Los datos son: "
				+ data.getId()
				+" --> "+ data.getNombre() 
				+" --> "+ data.getDescripcion()
				+" --> "+ data.getActivo());
			response = jdbcTemplate.update(sql, 
				data.getId(),
				data.getNombre(), 
				data.getDescripcion(),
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
	public int delTipoProductos(BigInteger data) {
		LOG.info("Eliminamos los datos del producto -----------> ");
		String sql = "call del_tpproductos(?);";
		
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
