package com.almaximo.bean;

import java.io.Serializable;
import java.math.BigInteger;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * Clase generada para Class BeanDatos.
 *
 * @author familia
 * @modifico familia
 */
public class BeanDatos implements Serializable {
	
	/** Declaracion de la Constante serialVersionUID. */
	private static final long serialVersionUID = -7016453382601131581L;
	
	/** Declaracion de variable id. */
	private BigInteger id;
	
	/** Declaracion de variable nombre. */
	private String nombre;
	
	/** Declaracion de variable descripcion. */
	private String descripcion;
	
	/** Declaracion de variable activo. */
	@JsonDeserialize(using = ActivoDeserializer.class)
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
	 * Obtiene el nombre.
	 *
	 * @return el nombre
	 */
	public String getNombre() {
		return nombre;
	}
	
	/**
	 * Establece el nombre.
	 *
	 * @param nombre el nuevo nombre
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	/**
	 * Obtiene el descripcion.
	 *
	 * @return el descripcion
	 */
	public String getDescripcion() {
		return descripcion;
	}
	
	/**
	 * Establece el descripcion.
	 *
	 * @param descripcion el nuevo descripcion
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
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
	
	public static class ActivoDeserializer extends JsonDeserializer<Integer> {
		@Override
		public Integer deserialize(JsonParser p, DeserializationContext ctxt) throws java.io.IOException {
			JsonNode node = p.getCodec().readTree(p);
			if (node.isBoolean()) {
				return node.asBoolean() ? 1 : 0;
			}
			if (node.isNumber()) {
				return node.intValue();
			}
			if (node.isTextual()) {
				String value = node.asText().trim();
				if ("true".equalsIgnoreCase(value) || "1".equals(value)) {
					return 1;
				}
				if ("false".equalsIgnoreCase(value) || "0".equals(value)) {
					return 0;
				}
			}
			throw ctxt.weirdStringException(node.asText(), Integer.class, "Valor de activo inválido");
		}
	}
	
}
