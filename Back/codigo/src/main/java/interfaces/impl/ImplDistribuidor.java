package interfaces.impl;

import java.math.BigInteger;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almaximo.bean.BeanDistribuidor;
import com.almaximo.services.SrvDistribuidor;

import interfaces.IntDistribuidor;


@Service
public class ImplDistribuidor implements IntDistribuidor {

	@Autowired
	private SrvDistribuidor servDistribuidor;
	
	public List<BeanDistribuidor> getDistribuidor(BigInteger idproducto) {
		return servDistribuidor.getDistribuidor(idproducto);
	}

	public int saveDistribuidor(BeanDistribuidor data) {
		if (data.getId() == null || BigInteger.ZERO.equals(data.getId())) {
			return servDistribuidor.saveDistribuidor(data);
		} else {
			return servDistribuidor.updDistribuidor(data);
		}
	}
	
	public int delDistribuidor(BigInteger data) {
		if (data == null || BigInteger.ZERO.equals(data)) {
			return 0;
		} else {
			return servDistribuidor.delDistribuidor(data);
		}
	}
}
