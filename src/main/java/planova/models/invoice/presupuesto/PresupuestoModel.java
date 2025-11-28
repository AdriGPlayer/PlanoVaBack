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
@Table(name = "presupuestos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PresupuestoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_generales")
    private Long idGenerales;
    @Column(name = "id_petreos")
    private Long idPetreos;
    @Column(name = "id_mano_obra")
    private Long idManoObra;
    @Column(name = "id_herramienta_menor")
    private Long idHerramientaMenor;
    @Column(name = "id_maquinaria")
    private Long idMaquinaria;
    @Column(name = "id_gastos_indirectos")
    private Long idGastosIndirectos;

}
