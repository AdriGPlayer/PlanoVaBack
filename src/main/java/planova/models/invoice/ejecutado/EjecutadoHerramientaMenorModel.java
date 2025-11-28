package planova.models.invoice.ejecutado;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Ejecutado_herramienta_menor")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EjecutadoHerramientaMenorModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_ejecutado")
    private Long idEjecutado;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "cantidad")
    private Long cantidad;
    @Column(name = "precio_unitario")
    private double precioUnitario;
    @Column(name = "total")
    private double total; // total = cantidad * precioUnitario
}
