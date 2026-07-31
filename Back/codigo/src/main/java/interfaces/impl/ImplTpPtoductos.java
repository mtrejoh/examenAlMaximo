package interfaces.impl;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.almaximo.bean.BeanDatos;
import com.almaximo.services.SrvTpProductos;

import interfaces.IntTpProductos;


/**
 * Clase generada para Class ImplTpPtoductos.
 *
 * @author familia
 * @modifico familia
 */
@Service
public class ImplTpPtoductos implements IntTpProductos {

	/** Declaracion de variable tp productos. */
	@Autowired
	private SrvTpProductos tpProductos;
	
	
	/**
	 * Obtiene el tipo productos.
	 *
	 * @return el tipo productos
	 */
	public List<BeanDatos> getTipoProductos() {
		return tpProductos.getTipoProductos();
	}

	
	/**
	 * Save tipo productos.
	 *
	 * @param data the data
	 * @return el int
	 */
	public int saveTipoProductos(BeanDatos data) {
		if (data.getId() == null || BigInteger.ZERO.equals(data.getId())) {
			return tpProductos.saveTipoProductos(data);
		} else {
			return tpProductos.updTipoProductos(data);
		}
	}
	
	
	/**
	 * ELiminamos tipo productos.
	 *
	 * @param data the data
	 * @return el int
	 */
	public int delTipoProductos(BigInteger data) {
		if (data == null || BigInteger.ZERO.equals(data)) {
			return 0;
		} else {
			return tpProductos.delTipoProductos(data);
		}
	}
}
