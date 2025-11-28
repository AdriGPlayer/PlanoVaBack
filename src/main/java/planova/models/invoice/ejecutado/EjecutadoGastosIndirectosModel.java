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
@Table(name = "ejecutado_gastos_indirectos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EjecutadoGastosIndirectosModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_ejecutado")
    private Long IdEjecutado; // apunta a la tabla EjecutadoModel
    @Column(name = "concepto")
    private String concepto;
    @Column(name = "monto")
    private double monto;
}
