package planova.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import planova.models.EmpleadoModel;
import planova.services.EmpleadoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/empleado")
public class EmpleadoController {

    @Autowired
    private EmpleadoService service;

    @PostMapping("/save")
    public ResponseEntity<EmpleadoModel> saveEmpleado(@RequestBody EmpleadoModel entity) {
        try {
            EmpleadoModel empleado = service.saveEmpleado(entity);
            return ResponseEntity.ok(empleado);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<EmpleadoModel>> getEmpleados() {
        try {
            return ResponseEntity.ok(service.getEmpleados());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

}
