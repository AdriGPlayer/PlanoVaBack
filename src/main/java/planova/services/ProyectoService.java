package planova.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import planova.models.proyecto.EstatusProyecto;
import planova.models.proyecto.ProyectoModel;
import planova.repositories.ProyectoRepository;

@Service
public class ProyectoService {

    @Autowired
    private ProyectoRepository proyectoRepository;

    public ProyectoModel save(ProyectoModel proyecto) {
        return proyectoRepository.save(proyecto);
    }

    public List<ProyectoModel> getByEstatus(EstatusProyecto estatus) {
        return proyectoRepository.findByEstatus(estatus);
    }

    public List<ProyectoModel> getByResponsable(Long idResponsable) {
        return proyectoRepository.findByIdResponsable(idResponsable);
    }

    public List<ProyectoModel> getByEstatusNot(EstatusProyecto estatus) {
        return proyectoRepository.findByEstatusNot(estatus);
    }

    public List<ProyectoModel> getByMunicipio(Long idMunicipio) {
        return proyectoRepository.findByIdMunicipio(idMunicipio);
    }

    public List<ProyectoModel> getByNombre(String nombre) {
        return proyectoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<ProyectoModel> getByNombreAndMunicipio(String nombre, Long municipio) {
        return proyectoRepository.findByNombreContainingIgnoreCaseAndIdMunicipio(nombre, municipio);

    }

}
