package planova.services;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import planova.models.EmpleadoModel;
import planova.repositories.EmpleadoRepository;

@Service
public class AuthService {

    @Autowired
    private EmpleadoRepository repository;

    @Autowired
    private EncryptionService encryptionService;

    public String getUserType(String usename, String password) {
        String encryptedPassword = encryptionService.encryptPassword(password);
        EmpleadoModel empleado = repository.findByUsernameAndPassword(usename, encryptedPassword);

        return (empleado != null) ? empleado.getTipoUsuario().name() : null;
    }

    public Map<String, Object> login(Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        String encryptedPassword = encryptionService.encryptPassword(password);
        EmpleadoModel empleado = repository.findByUsernameAndPassword(username, encryptedPassword);

        Map<String, Object> response = new HashMap<>();
        if (empleado != null) {
            response.put("status", "success");
            response.put("userType", empleado.getTipoUsuario().name());
        } else {
            response.put("status", "failure");
            response.put("message", "Invalid username or password");
        }
        return response;

    }

}
