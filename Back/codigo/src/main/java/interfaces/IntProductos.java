package interfaces;

import java.math.BigInteger;
import java.util.List;

import com.almaximo.bean.BeanProductos;


/**
 * Clase generada para Interface IntProductos.
 *
 * @author <mtrejoh>
 * @modifico <mtrejoh>
 */
public interface IntProductos {
	
	/**
	 * Obtiene el productos.
	 *
	 * @return el productos
	 */
	List<BeanProductos> getProductos() ;
	
	/**
	 * Obtiene el productos.
	 *
	 * @param data the data
	 * @return el productos
	 */
	List<BeanProductos> getProductos(BeanProductos data) ;
	
	/**
	 * Save productos.
	 *
	 * @param data the data
	 * @return el int
	 */
	int saveProductos(BeanProductos data);
	
	
	/**
	 * Del productos.
	 *
	 * @param data the data
	 * @return el int
	 */
	int delProductos(BigInteger data);
}
