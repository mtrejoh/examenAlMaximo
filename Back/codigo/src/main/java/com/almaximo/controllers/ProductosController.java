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

import com.almaximo.bean.BeanProductos;
import com.almaximo.bean.BeanResponse;
import com.almaximo.utils.ConvDatos;
import com.almaximo.utils.DatResponse;

import interfaces.IntProductos;
import jakarta.websocket.server.PathParam;


/**
 * Clase generada para Class ProductosController.
 *
 * @author familia
 * @modifico familia
 */
@RestController
@RequestMapping("/productos")
// Solo para que cargue el front, en publico esto cambia
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProductosController {

	/** Declaracion de la Constante LOG. */
	private static final Logger LOG = LoggerFactory.getLogger(ProductosController.class);

	/** Declaracion de variable intproductos. */
	@Autowired
	private IntProductos intproductos;

	/** Declaracion de variable mi response. */
	@Autowired
	private DatResponse miResponse;

	
	/**
	 * Obtiene el listado de productos.
	 *
	 * @return el productos
	 */
	@GetMapping
	public ResponseEntity<List<BeanProductos>> getProductos() {
		return ResponseEntity.ok(intproductos.getProductos());
	}

	@GetMapping(value = "/buscar")
	public ResponseEntity<List<BeanProductos>> getProductos(
			@PathParam(value = "clave") String clave,
			@PathParam(value = "nombre") String nombre,
			@PathParam(value = "tipo") String tipo,
			@PathParam(value = "activo") String activo
		) {
		LOG.info("Entro con parametros");
		
		BeanProductos data = new BeanProductos();
		data.setClave( ConvDatos.getString(clave) );
		data.setProducto( ConvDatos.getString(nombre) );
		data.setTipo( ConvDatos.getString(tipo) );
		data.setActivo( ConvDatos.getInt(activo));
		
		return ResponseEntity.ok(intproductos.getProductos(data));
	}
	
	/**
	 * Save tp productos.
	 *
	 * @param data the data
	 * @return el response entity
	 */
	@PostMapping
	public ResponseEntity<BeanResponse> saveProductos(@RequestBody BeanProductos data) {
		LOG.info("Entramos a saveProductos");
		return getOperacion(data);
	}

	
	/**
	 * Update productos.
	 *
	 * @param data the data
	 * @return el response entity
	 */
	@PutMapping
	public ResponseEntity<BeanResponse> updateProductos(@RequestBody BeanProductos data) {
		LOG.info("Entramos a UpdProductos");
		return getOperacion(data);
	}

	
	/**
	 * Del productos.
	 *
	 * @param idProducto the id producto
	 * @return el response entity
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<BeanResponse> delProductos(
			@PathVariable(name = "id") BigInteger idProducto) {
		LOG.info("Entramos a eliminacion de productos");
		int response = intproductos.delProductos(idProducto);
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
	private ResponseEntity<BeanResponse> getOperacion(BeanProductos data) {
		int response = intproductos.saveProductos(data);
		if (response == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(miResponse.getError("Ocurrió un error en el almacenamiento"));
		}
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(miResponse.getSuccess("Datos almacenados correctamente", data));
	}
}
