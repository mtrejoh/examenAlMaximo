package com.almaximo.utils;

import java.math.BigInteger;

public class ConvDatos {
	
	public static BigInteger getBg(Object obj) {
		String cad = "";
		try {
			cad = obj.toString();
			BigInteger data = new BigInteger(cad);
			return data;
		} catch(NullPointerException | NumberFormatException e) {
			BigInteger data = new BigInteger("0");
			return data;
		}
	}
	
	
	public static Double getDouble(Object obj) {
		String cad = "";
		Double response = 0.0;
		try {
			cad = obj.toString();
			response = Double.parseDouble(cad);
		} catch(NullPointerException | NumberFormatException e) {
		}
		return response;
	}
	
	
	public static boolean getBol(Object obj) {
		String cad = "";
		boolean response = false;
		try {
			cad = obj.toString();
		} catch(NullPointerException | NumberFormatException e) {
		}
		if("".equals(cad) || "0".equals(cad) || "false".equals(cad)) {
			response = false;
		} else  {
			response = true;
		}
		return response;
	}
	
	
	public static int getInt(Object obj) {
		String cad = "";
		int response = 0;
		try {
			cad = obj.toString();
			response = Integer.valueOf(cad);
		} catch(NullPointerException | NumberFormatException e) {
		}
		return response;
	}
	
	public static String getString(Object obj) {
		String cad = "";
		if(obj == null) {
			return cad;
		}
		try {
			cad = obj.toString();
		} catch(NullPointerException | NumberFormatException e) {
		}
		return cad;
	}
}
