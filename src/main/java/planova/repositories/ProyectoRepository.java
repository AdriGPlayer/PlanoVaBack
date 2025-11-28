package planova.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import planova.models.proyecto.EstatusProyecto;
import planova.models.proyecto.ProyectoModel;

public interface ProyectoRepository extends JpaRepository<ProyectoModel, Long> {
    List<ProyectoModel> findByIdResponsable(Long idResponsable);

    List<ProyectoModel> findByEstatus(EstatusProyecto estatus);

    List<ProyectoModel> findByEstatusNot(EstatusProyecto estatus);

    List<ProyectoModel> findByIdMunicipio(Long idMunicipio);

    List<ProyectoModel> findByNombreContainingIgnoreCase(String nombre);

    List<ProyectoModel> findByNombreContainingIgnoreCaseAndIdMunicipio(
            String nombre,
            Long idMunicipio);

}
