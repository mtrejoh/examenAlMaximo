package com.almaximo.controllers;

import java.math.BigInteger;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.almaximo.bean.BeanDatos;
import com.almaximo.bean.BeanResponse;
import com.almaximo.utils.DatResponse;

import interfaces.IntTpProductos;


/**
 * Clase generada para Class TProductoController.
 *
 * @author familia
 * @modifico familia
 */
@RestController
@RequestMapping("/tpproductos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class TProductoController {
	
	/** Declaracion de la Constante LOG. */
	private static final Logger LOG = LoggerFactory.getLogger(TProductoController.class);
	
	/** Declaracion de variable tp productos. */
	@Autowired
	private IntTpProductos tpProductos;
	
	/** Declaracion de variable mi response. */
	@Autowired
	private DatResponse miResponse;
	
	
	/**
	 * Obtiene el tp productos.
	 *
	 * @return el tp productos
	 */
	@GetMapping
	public ResponseEntity<List<BeanDatos>> getTpProductos() {
		LOG.info("Entramos a getTpProductos");
		return ResponseEntity.ok( tpProductos.getTipoProductos() );
	}
	
	/**
	 * Save tp productos.
	 *
	 * @param data the data
	 * @return el response entity
	 */
	@PostMapping
	public ResponseEntity<BeanResponse> saveTpProductos(@RequestBody BeanDatos data) {
		LOG.info("Entramos a saveTpProductos");
		return getOperacion(data);
	}
	
	
	/**
	 * Update productos.
	 *
	 * @param data the data
	 * @return el response entity
	 */
	@PutMapping
	public ResponseEntity<BeanResponse> updateTpProductos(@RequestBody BeanDatos data) {
		LOG.info("Entramos a UpdProductos");
		return getOperacion(data);
	}
	
	
	/**
	 * Del tp productos.
	 *
	 * @param idProducto the id producto
	 * @return el response entity
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<BeanResponse> delTpProductos(
			@PathVariable(name = "id") BigInteger idProducto) {
		LOG.info("Entramos a eliminacion de productos");
		int response = tpProductos.delTipoProductos(idProducto);
		if (response == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(miResponse.getError("Ocurrió un error en la eliminacion"));
		}
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(miResponse.getSuccess("Datos eliminados correctamente", idProducto));
	}

	
	/**
	 * Obtiene el operacion.
	 *
	 * @param data the data
	 * @return el operacion
	 */
	private ResponseEntity<BeanResponse> getOperacion(BeanDatos data) {
		int response = tpProductos.saveTipoProductos(data);
		if( response == 0) {
			return ResponseEntity
	                .status(HttpStatus.BAD_REQUEST)
	                .body(miResponse.getError("Ocurrió un error en el almacenamiento"));
		}
		return ResponseEntity
	            .status(HttpStatus.CREATED)
	            .body(miResponse.getSuccess("Datos almacenados correctamente", data));
	}
}
