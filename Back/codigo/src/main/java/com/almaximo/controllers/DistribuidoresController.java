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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.almaximo.bean.BeanDistribuidor;
import com.almaximo.bean.BeanResponse;
import com.almaximo.utils.DatResponse;

import interfaces.IntDistribuidor;
import jakarta.websocket.server.PathParam;



/**
 * Clase generada para Class DistribuidorController.
 *
 * @author familia
 * @modifico familia
 */
@RestController
@RequestMapping("/distribuidores")
// Solo para que cargue el front, en publico esto cambia
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class DistribuidoresController {

	/** Declaracion de la Constante LOG. */
	private static final Logger LOG = LoggerFactory.getLogger(DistribuidoresController.class);

	/** Declaracion de variable intDistribuidor. */
	@Autowired
	private IntDistribuidor intDistribuidor;

	/** Declaracion de variable mi response. */
	@Autowired
	private DatResponse miResponse;

	
	/**
	 * Obtiene el listado de Distribuidor.
	 *
	 * @return el Distribuidor
	 */
	@GetMapping
	public ResponseEntity<List<BeanDistribuidor>> getDistribuidor(
			@RequestParam(value = "id") BigInteger idproducto
		) {
		LOG.info("Entramos a getDistribuidor: "+ idproducto);
		return ResponseEntity.ok(intDistribuidor.getDistribuidor(idproducto));
	}

	
	/**
	 * Save tp Distribuidor.
	 *
	 * @param data the data
	 * @return el response entity
	 */
	@PostMapping
	public ResponseEntity<BeanResponse> saveDistribuidor(@RequestBody BeanDistribuidor data) {
		LOG.info("Entramos a saveDistribuidor");
		LOG.info("Los datos son: "
				+ data.getId()
				+" --> "+ data.getClave()
				+" --> "+ data.getProducto()
				+" --> "+ data.getProveedor()
				+" --> "+ data.getPrecio()
				+" --> "+ data.getActivo()
			);
		
		return getOperacion(data);
	}

	
	/**
	 * Update Distribuidor.
	 *
	 * @param data the data
	 * @return el response entity
	 */
	@PutMapping
	public ResponseEntity<BeanResponse> updateDistribuidor(@RequestBody BeanDistribuidor data) {
		LOG.info("Entramos a UpdDistribuidor");
		return getOperacion(data);
	}

	
	/**
	 * Del Distribuidor.
	 *
	 * @param idProducto the id producto
	 * @return el response entity
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<BeanResponse> delDistribuidor(
			@PathVariable(name = "id") BigInteger idProducto) {
		LOG.info("Entramos a eliminacion de Distribuidor");
		int response = intDistribuidor.delDistribuidor(idProducto);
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
	private ResponseEntity<BeanResponse> getOperacion(BeanDistribuidor data) {
		int response = intDistribuidor.saveDistribuidor(data);
		if (response == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(miResponse.getError("Ocurrió un error en el almacenamiento"));
		}
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(miResponse.getSuccess("Datos almacenados correctamente", data));
	}
}
