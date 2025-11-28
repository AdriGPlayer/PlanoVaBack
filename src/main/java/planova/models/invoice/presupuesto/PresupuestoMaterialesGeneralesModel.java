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
@Table(name = "presupuesto_materiales_generales")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PresupuestoMaterialesGeneralesModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_presupuesto")
    private Long idPresupuesto; // apunta a la tabla PresupuestoModel

    @Column(name = "material")
    private String material;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "precio_unitario")
    private double precioUnitario;
    @Column(name = "cantidad_material")
    private double cantidadMaterial;
    @Column(name = "total")
    private double total;

}
