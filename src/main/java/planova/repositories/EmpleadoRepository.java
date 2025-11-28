package planova.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import planova.models.EmpleadoModel;

public interface EmpleadoRepository extends JpaRepository<EmpleadoModel, Long> {
    EmpleadoModel findByUsernameAndPassword(String username, String password);
}
