package cl.duoc.app.clients;

import cl.duoc.app.model.VentaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "ms-ventas-db",
        url = "http://localhost:8383"
)
public interface IVentasDbFeignClient {

    @PostMapping("/ventas")
    VentaDTO crearVenta(@RequestBody VentaDTO ventaDTO);

}
