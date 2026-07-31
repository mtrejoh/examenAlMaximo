package com.almaximo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Clase generada para Class ProductosApplication.
 *
 * @author familia
 * @modifico familia
 */
@SpringBootApplication
@ComponentScan(basePackages = {"com.almaximo", "interfaces"})
public class ProductosApplication {

	/**
	 * Metodo principal.
	 *
	 * @param args los argumentos
	 */
	public static void main(String[] args) {
		SpringApplication.run(ProductosApplication.class, args);
	}

}
