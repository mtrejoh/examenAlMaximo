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


/**
 * Clase generada para Class SrvProveedores.
 *
 * @author familia
 * @modifico familia
 */
@Repository
public class SrvProveedores {
	
	/** Declaracion de la Constante LOG. */
	private static final Logger LOG = LoggerFactory.getLogger(SrvProveedores.class);
	
	/** Declaracion de variable jdbc template. */
	@Autowired
	private JdbcTemplate jdbcTemplate;

	
	/**
	 * Obtiene el proveedores.
	 *
	 * @return el proveedores
	 */
	public List<BeanDatos> getProveedores() {
		LOG.info("Obtenemos los datos Proveedores");
		
		String sql = "call get_provedores(0, '', 0);";
		
		return jdbcTemplate.query(sql, (rs, rowNum) -> {
			BeanDatos beanData = new BeanDatos();
			beanData.setId( ConvDatos.getBg(rs.getString("id")) );
			beanData.setNombre(rs.getString("nombre"));
			beanData.setDescripcion(rs.getString("descripcion"));
			
			return beanData;
		});
	}
	
	
	/**
	 * Save proveedores.
	 *
	 * @param data the data
	 * @return el int
	 */
	public int saveProveedores(BeanDatos data) {
		LOG.info("Almacenamos los datos del Proveedor -----------> ");
		String sql = "call add_provedores(?, ?);";
		
		int response = 0;
		try {
			LOG.info("Los datos son: "
					+" --> "+ data.getNombre()
					+" --> "+ data.getDescripcion());
			
			response = jdbcTemplate.update(sql, 
				data.getNombre(),
				data.getDescripcion());
		} catch (Exception e) {
			LOG.error(e.getCause().toString());
		}
		return response;
	}
	
	
	/**
	 * Upd proveedores.
	 *
	 * @param data the data
	 * @return el int
	 */
	public int updProveedores(BeanDatos data) {
		LOG.info("Almacenamos los datos del Proveedor -----------> ");
		String sql = "call upd_provedores(?, ?, ?);";
		
		int response = 0;
		try {
			LOG.info("Los datos son: "
				+ data.getId()
				+" --> "+ data.getNombre() 
				+" --> "+ data.getDescripcion());
			
			response = jdbcTemplate.update(sql, 
				data.getId(),
				data.getNombre(), 
				data.getDescripcion());
		} catch (Exception e) {
			LOG.error(e.getCause().toString());
		}
		return response;
	}
	
	
	/**
	 * ELiminacion de Proveedores.
	 *
	 * @param data the data
	 * @return el int
	 */
	public int delProveedores(BigInteger data) {
		LOG.info("Eliminamos los datos del Proveedor -----------> ");
		String sql = "call del_provedores(?);";
		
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
