package ap1.jhon.silva.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import java.time.LocalDate;

@Data
@Document(collection = "product")
public class product {

    @Id
    private String id;

    private String nombre;
    private double precio;
    private int stock;
    private String categoria;
    private String marca;
    private String sku;
    private boolean activo = true;
    private LocalDate fechaCreacion;

    private String descripcion;
    private double valoracion;

}
