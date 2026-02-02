package cl.duoc.app.clients;

import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import cl.duoc.app.model.TransactionDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "ms-ventas-webpay-amb",
        url = "http://localhost:8484"
)
public interface IWebPayAmbFeignClient {

    @PostMapping("/init-transaction")
    InitTransactionResponse initTransaccion(
            @RequestBody InitTransaction initTransaction
    );

    @PutMapping("/commit-transaction/{token}")
    TransactionDTO commitTransaction(
            @PathVariable("token") String token
    );
}
