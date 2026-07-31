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

import interfaces.IntProveedores;


/**
 * Clase generada para Class ProveedorController.
 *
 * @author familia
 * @modifico familia
 */
@RestController
@RequestMapping("/proveedores")
// Solo para que cargue el front, en publico esto cambia
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProveedoresController {

	/** Declaracion de la Constante LOG. */
	private static final Logger LOG = LoggerFactory.getLogger(ProveedoresController.class);

	/** Declaracion de variable intProveedores. */
	@Autowired
	private IntProveedores intProveedores;

	/** Declaracion de variable mi response. */
	@Autowired
	private DatResponse miResponse;

	
	/**
	 * Obtiene el listado de Proveedor.
	 *
	 * @return el Proveedor
	 */
	@GetMapping
	public ResponseEntity<List<BeanDatos>> getProveedor() {
		return ResponseEntity.ok(intProveedores.getProveedores());
	}

	
	/**
	 * Save tp Proveedor.
	 *
	 * @param data the data
	 * @return el response entity
	 */
	@PostMapping
	public ResponseEntity<BeanResponse> saveProveedor(@RequestBody BeanDatos data) {
		LOG.info("Entramos a saveProveedor");
		return getOperacion(data);
	}

	
	/**
	 * Update Proveedor.
	 *
	 * @param data the data
	 * @return el response entity
	 */
	@PutMapping
	public ResponseEntity<BeanResponse> updateProveedor(@RequestBody BeanDatos data) {
		LOG.info("Entramos a UpdProveedor");
		return getOperacion(data);
	}

	
	/**
	 * Eliminacion de Proveedor.
	 *
	 * @param idProducto the id producto
	 * @return el response entity
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<BeanResponse> delProveedor(
			@PathVariable(name = "id") BigInteger idProducto) {
		LOG.info("Entramos a eliminacion de Proveedor");
		int response = intProveedores.delProveedores(idProducto);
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
		int response = intProveedores.saveProveedores(data);
		if (response == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(miResponse.getError("Ocurrió un error en el almacenamiento"));
		}
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(miResponse.getSuccess("Datos almacenados correctamente", data));
	}
}
