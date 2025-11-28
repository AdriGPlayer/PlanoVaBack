package planova.models.invoice;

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
@Table(name = "invoices")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InvoiceModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_impuesto")
    private Long idImpuesto;

    @Column(name = "id_presupuesto")
    private Long idPresupuesto; // hace referencia al modelo de PresupuestoModel

    @Column(name = "id_ejecutado")
    private Long idEjecutado;

    @Column(name = "cantidad_presupuestada")
    private double cantidadPresupuestada;

    @Column(name = "cantidad_ejecutada")
    private double cantidadEjecutada;

}
