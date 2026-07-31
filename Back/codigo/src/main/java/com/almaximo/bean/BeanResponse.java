package com.almaximo.bean;

import java.io.Serializable;

/**
 * Clase generada para Class BeanResponse.
 *
 * @author familia
 * @modifico familia
 */
public class BeanResponse implements Serializable {
	
	/** Declaracion de variable code. */
	private int code;
	
	/** Declaracion de variable status. */
	private boolean status;
	
	/** Declaracion de variable messaje. */
	private String messaje;
	
	/** Declaracion de variable data. */
	private Object data;
	
	/**
	 * Obtiene el code.
	 *
	 * @return el code
	 */
	public int getCode() {
		return code;
	}
	
	/**
	 * Establece el code.
	 *
	 * @param code el nuevo code
	 */
	public void setCode(int code) {
		this.code = code;
	}
	
	/**
	 * Obtiene el status.
	 *
	 * @return el status
	 */
	public boolean getStatus() {
		return status;
	}
	
	/**
	 * Establece el status.
	 *
	 * @param status el nuevo status
	 */
	public void setStatus(boolean status) {
		this.status = status;
	}
	
	/**
	 * Obtiene el messaje.
	 *
	 * @return el messaje
	 */
	public String getMessaje() {
		return messaje;
	}
	
	/**
	 * Establece el messaje.
	 *
	 * @param messaje el nuevo messaje
	 */
	public void setMessaje(String messaje) {
		this.messaje = messaje;
	}
	
	/**
	 * Obtiene el data.
	 *
	 * @return el data
	 */
	public Object getData() {
		return data;
	}
	
	/**
	 * Establece el data.
	 *
	 * @param data el nuevo data
	 */
	public void setData(Object data) {
		this.data = data;
	}
	
}
