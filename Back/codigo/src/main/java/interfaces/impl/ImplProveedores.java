package interfaces.impl;

import java.math.BigInteger;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almaximo.bean.BeanDatos;
import com.almaximo.services.SrvProveedores;

import interfaces.IntProveedores;

@Service
public class ImplProveedores implements IntProveedores {

	@Autowired
	private SrvProveedores proveedores;
	
	public List<BeanDatos> getProveedores() {
		return proveedores.getProveedores();
	}

	/**
	 * Save tipo productos.
	 *
	 * @param data the data
	 * @return el int
	 */
	public int saveProveedores(BeanDatos data) {
		if (data.getId() == null || BigInteger.ZERO.equals(data.getId())) {
			return proveedores.saveProveedores(data);
		} else {
			return proveedores.updProveedores(data);
		}
	}
	
	
	/**
	 * Del tipo productos.
	 *
	 * @param data the data
	 * @return el int
	 */
	public int delProveedores(BigInteger data) {
		if (data == null || BigInteger.ZERO.equals(data)) {
			return 0;
		} else {
			return proveedores.delProveedores(data);
		}
	}
}
