package interfaces;

import java.math.BigInteger;
import java.util.List;

import com.almaximo.bean.BeanDatos;

/**
 * Clase generada para Interface IntTpProductos.
 *
 * @author familia
 * @modifico familia
 */
public interface IntTpProductos {
	
	/**
	 * Obtiene el tipo productos.
	 *
	 * @return el tipo productos
	 */
	List<BeanDatos> getTipoProductos();
	
	/**
	 * Save tipo productos.
	 *
	 * @param data the data
	 * @return el map
	 */
	int saveTipoProductos(BeanDatos data);
	
	
	/**
	 * Eliminamos un tipo de producto.
	 *
	 * @param data the data
	 * @return el int
	 */
	int delTipoProductos(BigInteger data);
}
