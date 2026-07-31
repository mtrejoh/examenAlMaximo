package com.almaximo.services;

import java.math.BigInteger;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.almaximo.bean.BeanDistribuidor;
import com.almaximo.utils.ConvDatos;


/**
 * Clase generada para Class SrvDistribuidor.
 *
 * @author familia
 * @modifico familia
 */
@Repository
public class SrvDistribuidor {
	/** Declaracion de la Constante LOG. */
	private static final Logger LOG = LoggerFactory.getLogger(SrvDistribuidor.class);
	
	/** Declaracion de variable jdbc template. */
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	
	/**
	 * Obtiene el listado de Distribuidor.
	 *
	 * @return el Distribuidor
	 */
	public List<BeanDistribuidor> getDistribuidor(BigInteger idproducto) {
		String sql = "call get_prodprov(0, ?, '', '', '', 0);";
		LOG.info("Obtenemos los datos del Distribuidor");
		return jdbcTemplate.query(sql, (rs, rowNum) -> {
			BeanDistribuidor beanData = new BeanDistribuidor();
			beanData.setId( ConvDatos.getBg(rs.getString("id")) );
			beanData.setProducto( ConvDatos.getBg(rs.getString("producto")) );
			beanData.setProveedor( ConvDatos.getBg(rs.getString("proveedor")) );
			beanData.setNomprovedor(rs.getString("nomproveedor"));
			beanData.setClave(rs.getString("cveproducto"));
			beanData.setPrecio( ConvDatos.getDouble(rs.getString("precio")) );
			beanData.setActivo( ConvDatos.getInt(rs.getString("activo")) );
			
			return beanData;
		}, idproducto);
	}
	
	
	public int saveDistribuidor(BeanDistribuidor data) {
		LOG.info("Almacenamos los datos del Distribuidor -----------> ");
		String sql = "call add_prodprovedor(?, ?, ?, ?, ?);";
		
		int response = 0;
		try {
			LOG.info("Los datos son: "
					+ data.getId()
					+" --> "+ data.getClave()
					+" --> "+ data.getProducto()
					+" --> "+ data.getProveedor()
					+" --> "+ data.getPrecio()
					+" --> "+ data.getActivo()
				);
			
			response = jdbcTemplate.update(sql, 
				data.getProducto(),
				data.getProveedor(),
				data.getClave(), 
				data.getPrecio(),
				data.getActivo()
			);
		} catch (Exception e) {
			LOG.error(e.getCause().toString());
		}
		return response;
	}
	
	
	public int updDistribuidor(BeanDistribuidor data) {
		LOG.info("Almacenamos los datos del Distribuidor -----------> ");
		String sql = "call upd_prodprovedor(?, ?, ?, ?, ?, ?);";
		
		int response = 0;
		try {
			LOG.info("Los datos son: "
				+ data.getId()
				+" --> "+ data.getProducto()
				+" --> "+ data.getProveedor()
				+" --> "+ data.getClave()
				+" --> "+ data.getPrecio()
				+" --> "+ data.getActivo()
			);
			
			response = jdbcTemplate.update(sql, 
				data.getId(),
				data.getProducto(),
				data.getProveedor(),
				data.getClave(), 
				data.getPrecio(),
				data.getActivo()
			);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}
	
	
	/**
	 * ELiminacion de Distribuidor.
	 *
	 * @param data the data
	 * @return el int
	 */
	public int delDistribuidor(BigInteger data) {
		LOG.info("Eliminamos los datos del Distribuidor -----------> ");
		String sql = "call del_prodprovedor(?);";
		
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
