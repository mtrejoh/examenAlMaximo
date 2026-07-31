package interfaces;

import java.math.BigInteger;
import java.util.List;

import com.almaximo.bean.BeanDistribuidor;


/**
 * Clase generada para Interface IntDistribuidor.
 *
 * @author <mtrejoh>
 * @modifico <mtrejoh>
 */
public interface IntDistribuidor {
	
	/**
	 * Obtiene el Distribuidor.
	 *
	 * @return el Distribuidor
	 */
	List<BeanDistribuidor> getDistribuidor(BigInteger idproducto) ;
	
	/**
	 * Save Distribuidor.
	 *
	 * @param data the data
	 * @return el int
	 */
	int saveDistribuidor(BeanDistribuidor data);
	
	
	/**
	 * Del Distribuidor.
	 *
	 * @param data the data
	 * @return el int
	 */
	int delDistribuidor(BigInteger data);
}
