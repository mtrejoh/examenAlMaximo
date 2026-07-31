package com.almaximo.bean;

import java.io.Serializable;
import java.math.BigInteger;


/**
 * Clase generada para Class BeanDistribuidor.
 *
 * @author familia
 * @modifico familia
 */
public class BeanDistribuidor implements Serializable {
	
	/** Declaracion de la Constante serialVersionUID. */
	private static final long serialVersionUID = -3145767226938243479L;

	/** Declaracion de variable id. */
	private BigInteger id;
	
	/** Declaracion de variable clave. */
	private String clave;
	
	/** Declaracion de variable producto. */
	private BigInteger producto; 
	
	/** Declaracion de variable nomproducto. */
	private String nomproducto;
	
	/** Declaracion de variable provedor. */
	private BigInteger proveedor; 
	
	/** Declaracion de variable nomprovedor. */
	private String nomprovedor;
	
	/** Declaracion de variable precio. */
	private double precio; 
	
	/** Declaracion de variable p activo. */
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
	public BigInteger getProducto() {
		return producto;
	}

	/**
	 * Establece el producto.
	 *
	 * @param producto el nuevo producto
	 */
	public void setProducto(BigInteger producto) {
		this.producto = producto;
	}

	/**
	 * Obtiene el nomproducto.
	 *
	 * @return el nomproducto
	 */
	public String getNomproducto() {
		return nomproducto;
	}

	/**
	 * Establece el nomproducto.
	 *
	 * @param nomproducto el nuevo nomproducto
	 */
	public void setNomproducto(String nomproducto) {
		this.nomproducto = nomproducto;
	}

	/**
	 * Obtiene el provedor.
	 *
	 * @return el provedor
	 */
	public BigInteger getProveedor() {
		return proveedor;
	}

	/**
	 * Establece el provedor.
	 *
	 * @param provedor el nuevo provedor
	 */
	public void setProveedor(BigInteger proveedor) {
		this.proveedor = proveedor;
	}

	/**
	 * Obtiene el nomprovedor.
	 *
	 * @return el nomprovedor
	 */
	public String getNomprovedor() {
		return nomprovedor;
	}

	/**
	 * Establece el nomprovedor.
	 *
	 * @param nomprovedor el nuevo nomprovedor
	 */
	public void setNomprovedor(String nomprovedor) {
		this.nomprovedor = nomprovedor;
	}

	/**
	 * Obtiene el precio.
	 *
	 * @return el precio
	 */
	public double getPrecio() {
		return precio;
	}

	/**
	 * Establece el precio.
	 *
	 * @param precio el nuevo precio
	 */
	public void setPrecio(double precio) {
		this.precio = precio;
	}

	/**
	 * Obtiene el p activo.
	 *
	 * @return el p activo
	 */
	public int getActivo() {
		return activo;
	}

	/**
	 * Establece el p activo.
	 *
	 * @param pActivo el nuevo p activo
	 */
	public void setActivo(int activo) {
		this.activo = activo;
	}
}
