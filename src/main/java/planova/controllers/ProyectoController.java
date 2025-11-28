package planova.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import planova.models.proyecto.EstatusProyecto;
import planova.models.proyecto.ProyectoModel;

import planova.services.ProyectoService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/proyecto")
public class ProyectoController {

    @Autowired
    private ProyectoService service;

    @PostMapping("/save")
    public ResponseEntity<ProyectoModel> saveProyecto(@RequestBody ProyectoModel entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @GetMapping("/getProyectosByEstatus/{estatus}")
    public ResponseEntity<List<ProyectoModel>> getProyectosByEstatus(@PathVariable EstatusProyecto estatus) {
        return ResponseEntity.ok(service.getByEstatus(estatus));
    }

    @GetMapping("getByResponsable/{idResponsable}")
    public ResponseEntity<List<ProyectoModel>> getProyectosByResponsable(@PathVariable Long idResponsable) {
        return ResponseEntity.ok(service.getByResponsable(idResponsable));
    }

    @GetMapping("/getProyectosByEstatusNot/{estatus}")
    public ResponseEntity<List<ProyectoModel>> getProyectosByEstatusNot(@PathVariable EstatusProyecto estatus) {
        return ResponseEntity.ok(service.getByEstatusNot(estatus));
    }

    @GetMapping("/getProyectosByMunicipio/{idMunicipio}")
    public ResponseEntity<List<ProyectoModel>> getProyectosByMunicipio(@PathVariable Long idMunicipio) {
        return ResponseEntity.ok(service.getByMunicipio(idMunicipio));
    }

    @GetMapping("/getProyectoByNombre/{nombre}")
    public ResponseEntity<List<ProyectoModel>> getProyectoByNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(service.getByNombre(nombre));
    }

    @GetMapping("/getProyectoByNombreAndMunicipio/{nombre}/{municipio}")
    public ResponseEntity<List<ProyectoModel>> getProyectoByNombreAndMunicipio(@PathVariable String nombre,
            @PathVariable Long municipio) {
        return ResponseEntity.ok(service.getByNombreAndMunicipio(nombre, municipio));

    }

}
