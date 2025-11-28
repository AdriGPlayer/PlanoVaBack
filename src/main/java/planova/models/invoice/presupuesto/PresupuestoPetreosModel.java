package planova.models.invoice.presupuesto;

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
@Table(name = "presupuesto_petreos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PresupuestoPetreosModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_presupuesto")
    private Long idPresupuesto; // apunta a la tabla PresupuestoModel
    @Column(name = "material")
    private String material;
    @Column(name = "m2")
    private Long m2; // metros cuadrados
    @Column(name = "precio_m2")
    private double precioM2; // precio por metro cuadrado
    @Column(name = "total")
    private double total; // total = m2 * precioM2

}
