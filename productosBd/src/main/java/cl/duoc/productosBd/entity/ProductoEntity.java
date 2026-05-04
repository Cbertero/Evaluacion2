package cl.duoc.productosBd.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table (name = "productos")
@Builder

public class ProductoEntity {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre",  nullable = false,  length = 50)
    private String nombre;

    @Column (name = "precio", nullable = false)
    private Double precio;

    @Column (name = "descripcion", nullable = false, length = 100)
    private String descripcion;

}
