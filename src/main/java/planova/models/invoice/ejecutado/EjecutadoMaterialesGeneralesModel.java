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
@Table(name = "ejecutado_materiales_generales")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EjecutadoMaterialesGeneralesModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_ejecutado")
    private Long idEjecutado; // apunta a la tabla PresupuestoModel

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
