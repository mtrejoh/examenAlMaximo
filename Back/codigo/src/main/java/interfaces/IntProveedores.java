package interfaces;

import java.math.BigInteger;
import java.util.List;

import com.almaximo.bean.BeanDatos;


/**
 * Clase generada para Interface IntProveedores.
 *
 * @author familia
 * @modifico familia
 */
public interface IntProveedores {
	
	/**
	 * Obtiene el proveedores.
	 *
	 * @return el proveedores
	 */
	List<BeanDatos> getProveedores();
	
	/**
	 * Guardamos la informacion de proveedores.
	 *
	 * @param data the data
	 * @return el int
	 */
	int saveProveedores(BeanDatos data);
	
	/**
	 * ELiminamos datos de proveedores.
	 *
	 * @param data the data
	 * @return el int
	 */
	int delProveedores(BigInteger data);
}
