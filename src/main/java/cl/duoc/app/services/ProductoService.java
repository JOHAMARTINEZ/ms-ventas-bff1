package cl.duoc.app.services;

import cl.duoc.app.client.ProductoClient;
import cl.duoc.app.model.dto.ProductoDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoClient productoClient;

    public ProductoService(ProductoClient productoClient) {
        this.productoClient = productoClient;
    }

    public ProductoDTO crear(ProductoDTO dto) {
        return productoClient.crear(dto);
    }

    public List<ProductoDTO> listar() {
        return productoClient.listar();
    }

    public ProductoDTO obtenerPorId(Long id) {
        return productoClient.obtener(id);
    }

    public ProductoDTO actualizar(Long id, ProductoDTO dto) {
        return productoClient.actualizar(id, dto);
    }

    public void eliminar(Long id) {
        productoClient.eliminar(id);
    }
}
