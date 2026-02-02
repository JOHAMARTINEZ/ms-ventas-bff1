package cl.duoc.app.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductoDTO {

    private Long id;
    private String nombre;
    private Integer precio;
    private boolean activo;
}
