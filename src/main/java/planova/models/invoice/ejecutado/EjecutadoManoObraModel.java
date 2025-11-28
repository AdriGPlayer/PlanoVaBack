package planova.models.invoice.ejecutado;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Plantilla de empleado
 */

@Entity
@Table(name = "ejecutado_mano_obra")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EjecutadoManoObraModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_presupuesto")
    private Long idEjecutado;
    @Column(name = "id_mano_obra_det")
    private Long idManoObraDet; // apunta a la tabla ManoObraDetModel

    @Column(name = "tipo_mano_obra")
    private String tipoManoObra;
    @Column(name = "cantidad_elementos")
    private int cantidadElementos;
    @Column(name = "costo_unitario")
    private double costoUnitario;
    @Column(name = "total")
    private double total;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;
    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "horas_x_jornada")
    private double horasXJornada;
}
