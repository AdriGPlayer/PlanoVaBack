package planova.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import planova.models.MunicipioModel;
import planova.services.MunicipioService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/municipio")
public class MunicipioController {
    @Autowired
    private MunicipioService service;

    @PostMapping("/save")
    public ResponseEntity<MunicipioModel> saveMunicipio(@RequestBody MunicipioModel entity) {
        try {
            return ResponseEntity.ok(service.saveMunicipio(entity));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/getMunicipios")
    public ResponseEntity<List<MunicipioModel>> getMunicipos() {
        return ResponseEntity.ok(service.getMunicipiops());
    }

    @GetMapping("/getId/{nombre}")
    public ResponseEntity<Long> getByName(@PathVariable String nombre) {
        return ResponseEntity.ok(service.getMunicipioNombre(nombre));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<String> getById(@PathVariable Long id) {
        String nombre = service.getById(id).getNombre();
        return ResponseEntity.ok(nombre);
    }

}
