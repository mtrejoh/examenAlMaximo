package com.almaximo.bean;

import java.io.Serializable;
import java.math.BigInteger;


/**
 * Clase generada para Class BeanProductos.
 *
 * @author familia
 * @modifico familia
 */
public class BeanProductos implements Serializable {

	/** Declaracion de la Constante serialVersionUID. */
	private static final long serialVersionUID = 8429996514916820254L;
	
	/** Declaracion de variable id. */
	private BigInteger id;
	
	/** Declaracion de variable idtipo. */
	private int idtipo;
	
	/** Declaracion de variable clave. */
	private String clave;
	
	/** Declaracion de variable producto. */
	private String producto;
	
	/** Declaracion de variable tipo. */
	private String tipo;
	
	/** Declaracion de variable precio. */
	private Double precio;
	
	/** Declaracion de variable activo. */
	private int activo;
	
	/**
	 * Obtiene el id.
	 *
	 * @return el id
	 */
	public BigInteger getId() {
		return id;
	}
	
	/**
	 * Establece el id.
	 *
	 * @param id el nuevo id
	 */
	public void setId(BigInteger id) {
		this.id = id;
	}
	
	
	/**
	 * Obtiene el idtipo.
	 *
	 * @return el idtipo
	 */
	public int getIdtipo() {
		return idtipo;
	}

	/**
	 * Establece el idtipo.
	 *
	 * @param idtipo el nuevo idtipo
	 */
	public void setIdtipo(int idtipo) {
		this.idtipo = idtipo;
	}

	/**
	 * Obtiene el clave.
	 *
	 * @return el clave
	 */
	public String getClave() {
		return clave;
	}
	
	/**
	 * Establece el clave.
	 *
	 * @param clave el nuevo clave
	 */
	public void setClave(String clave) {
		this.clave = clave;
	}
	
	/**
	 * Obtiene el producto.
	 *
	 * @return el producto
	 */
	public String getProducto() {
		return producto;
	}
	
	/**
	 * Establece el producto.
	 *
	 * @param producto el nuevo producto
	 */
	public void setProducto(String producto) {
		this.producto = producto;
	}
	
	/**
	 * Obtiene el tipo.
	 *
	 * @return el tipo
	 */
	public String getTipo() {
		return tipo;
	}
	
	/**
	 * Establece el tipo.
	 *
	 * @param tipo el nuevo tipo
	 */
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	/**
	 * Obtiene el precio.
	 *
	 * @return el precio
	 */
	public Double getPrecio() {
		return precio;
	}
	
	/**
	 * Establece el precio.
	 *
	 * @param precio el nuevo precio
	 */
	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	/**
	 * Obtiene el activo.
	 *
	 * @return el activo
	 */
	public int getActivo() {
		return activo;
	}

	/**
	 * Establece el activo.
	 *
	 * @param activo el nuevo activo
	 */
	public void setActivo(int activo) {
		this.activo = activo;
	}
}
