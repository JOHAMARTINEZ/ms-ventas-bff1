package cl.duoc.app.services;

import cl.duoc.app.clients.IWebPayAmbFeignClient;
import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WebPayService {

    @Autowired
    IWebPayAmbFeignClient iWebPayAmbFeignClient;

    public InitTransactionResponse initTransaction(InitTransaction initTransaction){
        return iWebPayAmbFeignClient.initTransaction(initTransaction);
    }

}