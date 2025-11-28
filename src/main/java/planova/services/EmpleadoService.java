package planova.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import planova.models.EmpleadoModel;
import planova.repositories.EmpleadoRepository;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository repository;
    @Autowired
    private EncryptionService encryptionService;

    public EmpleadoModel saveEmpleado(EmpleadoModel empleado) {
        String encryptedPassword = encryptionService.encryptPassword(empleado.getPassword());
        empleado.setPassword(encryptedPassword);
        return repository.save(empleado);
    }

    public List<EmpleadoModel> getEmpleados() {
        return repository.findAll();
    }

}
