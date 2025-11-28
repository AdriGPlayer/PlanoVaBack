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
@Table(name = "ejecutado_maquinaria")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EjecutadoMaquinariaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_ejecutado")
    private Long idEjecutado;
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
