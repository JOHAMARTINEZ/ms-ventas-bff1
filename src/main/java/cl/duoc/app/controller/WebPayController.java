package cl.duoc.app.controller;

import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import cl.duoc.app.services.WebPayService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class WebPayController {

    @Autowired
    WebPayService webPayService;

    @PostMapping("/bff/init-transaction")
    public InitTransactionResponse initTransacion(
            @RequestBody InitTransaction initTransaction
    ){
        return webPayService.initTransaction(initTransaction);
    }

    // 🔵 retorno desde Webpay
    @GetMapping("/webpay/retorno")
    public String retornoWebpay(
            @RequestParam("token_ws") String token
    ) {
        return webPayService.confirmarPago(token);
    }

}
