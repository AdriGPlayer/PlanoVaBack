package planova.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import planova.models.MunicipioModel;

public interface MunicipioRepository extends JpaRepository<MunicipioModel, Long> {

    MunicipioModel findByNombre(String nombre);

}
