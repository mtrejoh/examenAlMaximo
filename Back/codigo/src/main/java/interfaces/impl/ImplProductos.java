package interfaces.impl;

import java.math.BigInteger;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almaximo.bean.BeanProductos;
import com.almaximo.services.SrvProductos;

import interfaces.IntProductos;


@Service
public class ImplProductos implements IntProductos {

	@Autowired
	private SrvProductos servProductos;
	
	public List<BeanProductos> getProductos() {
		return servProductos.getProductos();
	}
	
	public List<BeanProductos> getProductos(BeanProductos data) {
		return servProductos.getProductos(data);
	}

	public int saveProductos(BeanProductos data) {
		if (data.getId() == null || BigInteger.ZERO.equals(data.getId())) {
			return servProductos.saveProductos(data);
		} else {
			return servProductos.updProductos(data);
		}
	}
	
	public int delProductos(BigInteger data) {
		if (data == null || BigInteger.ZERO.equals(data)) {
			return 0;
		} else {
			return servProductos.delProductos(data);
		}
	}
}
