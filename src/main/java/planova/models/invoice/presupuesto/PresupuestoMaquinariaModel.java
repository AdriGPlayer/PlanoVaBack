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
@Table(name = "presupuesto_maquinaria")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PresupuestoMaquinariaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_presupuesto")
    private Long idPresupuesto; // apunta a la tabla PresupuestoModel
    @Column(name = "equipo")
    private String equipo;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "precio_dia")
    private double precioDia;
    @Column(name = "dias_operacion")
    private Long diasOperacion;
    @Column(name = "total")
    private double total; // total = precioDia * diasOperacion

}
