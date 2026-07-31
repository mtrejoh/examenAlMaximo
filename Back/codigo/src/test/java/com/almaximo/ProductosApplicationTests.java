package com.almaximo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.almaximo.bean.BeanDatos;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
class ProductosApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void debeDeserializarActivoComoBooleano() throws Exception {
		ObjectMapper objectMapper = new ObjectMapper();
		String json = "{\"nombre\":\"Prueba\",\"descripcion\":\"desc\",\"activo\":true}";

		BeanDatos beanDatos = objectMapper.readValue(json, BeanDatos.class);

		assertEquals(1, beanDatos.getActivo());
	}

}
