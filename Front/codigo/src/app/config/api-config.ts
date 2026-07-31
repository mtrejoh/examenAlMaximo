export const API_CONFIG = {
  baseUrl: 'http://localhost:8080',
  endpoints: {
    productos: '/productos',
    productosbus: '/productos/buscar',
    tpproductos: '/tpproductos',
    distribuidor: '/distribuidores',
    proveedor: '/proveedores',
  },
};

export const getApiUrl = (endpoint: keyof typeof API_CONFIG.endpoints): string => {
  return `${API_CONFIG.baseUrl}${API_CONFIG.endpoints[endpoint]}`;
};
