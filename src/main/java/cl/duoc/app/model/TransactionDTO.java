package cl.duoc.app.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class TransactionDTO {

    private String vci;

    private Integer amount;

    private String status;

    @JsonProperty("buy_order")
    private String buyOrder;

    @JsonProperty("session_id")
    private String sessionId;

    @JsonProperty("authorization_code")
    private String authorizationCode;

    @JsonProperty("payment_type_code")
    private String paymentTypeCode;

    @JsonProperty("response_code")
    private Integer responseCode;

    @JsonProperty("installments_number")
    private Integer installmentNumber;

    @JsonProperty("transaction_date")
    private String transactionDate;

    @JsonProperty("accounting_date")
    private String accountingDate;

    @JsonProperty("card_detail")
    private CardDetailDTO cardDetail;
}
