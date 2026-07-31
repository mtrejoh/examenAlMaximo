package com.almaximo.utils;

import org.springframework.stereotype.Component;

import com.almaximo.bean.BeanResponse;


/**
 * Clase generada para Class miResponse.
 *
 * @author familia
 * @modifico familia
 */
@Component
public class DatResponse {
	
	/**
	 * Obtiene el success.
	 *
	 * @param mensaje the mensaje
	 * @param data the data
	 * @return el success
	 */
	public BeanResponse getSuccess(final String mensaje, Object data) {
		BeanResponse response = new BeanResponse();
		response.setCode(200);
		response.setStatus(true);
		response.setMessaje(mensaje);
		if( data !=  null) {
			response.setData(data);
		}
		return response;
	}
	
	
	/**
	 * Obtiene el error.
	 *
	 * @param mensaje the mensaje
	 * @return el error
	 */
	public BeanResponse getError(final String mensaje) {
		BeanResponse response = new BeanResponse();
		response.setCode(201);
		response.setStatus(false);
		response.setMessaje(mensaje);
		response.setData("NO OK");
		
		return response;
	}
}
