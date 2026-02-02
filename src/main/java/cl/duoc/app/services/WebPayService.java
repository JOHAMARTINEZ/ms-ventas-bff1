package cl.duoc.app.services;

import cl.duoc.app.clients.IWebPayAmbFeignClient;
import cl.duoc.app.clients.IVentasDbFeignClient;
import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import cl.duoc.app.model.VentaDTO;
import cl.duoc.app.model.TransactionDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WebPayService {

    @Autowired
    private IWebPayAmbFeignClient webPayAmbFeignClient;

    @Autowired
    private IVentasDbFeignClient ventasDbFeignClient;

    public InitTransactionResponse initTransaction(
            InitTransaction initTransaction
    ) {
        return webPayAmbFeignClient.initTransaccion(initTransaction);
    }

    public String confirmarPago(String token) {

        TransactionDTO transaccion =
                webPayAmbFeignClient.commitTransaction(token);

        VentaDTO venta = new VentaDTO(
                transaccion.getBuyOrder(),
                transaccion.getSessionId(),
                transaccion.getAmount(),
                null,
                token,
                null
        );

        ventasDbFeignClient.crearVenta(venta);

        return "Pago confirmado y venta registrada correctamente ✅";
    }
}
