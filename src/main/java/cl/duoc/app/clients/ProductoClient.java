package cl.duoc.app.client;

import cl.duoc.app.model.dto.ProductoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        name = "ms-ventas-bs",
        url = "${ms.ventas.bs.url}"
)
public interface ProductoClient {

    @PostMapping("/productos")
    ProductoDTO crear(@RequestBody ProductoDTO dto);

    @GetMapping("/productos")
    List<ProductoDTO> listar();

    @GetMapping("/productos/{id}")
    ProductoDTO obtener(@PathVariable Long id);

    @PutMapping("/productos/{id}")
    ProductoDTO actualizar(@PathVariable Long id,
                           @RequestBody ProductoDTO dto);

    @DeleteMapping("/productos/{id}")
    void eliminar(@PathVariable Long id);
}
