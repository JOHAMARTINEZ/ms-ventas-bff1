package cl.duoc.app.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class VentaDTO {

    @JsonProperty("buy_order")
    private String buyOrder;

    @JsonProperty("session_id")
    private String sessionId;

    @JsonProperty("amount")
    private Integer amount;

    @JsonProperty("return_url")
    private String returnUrl;

    @JsonProperty("token")
    private String token;

    @JsonProperty("url")
    private String url;
}
