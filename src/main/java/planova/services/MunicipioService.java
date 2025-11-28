package planova.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import planova.models.MunicipioModel;
import planova.repositories.MunicipioRepository;

@Service
public class MunicipioService {

    @Autowired
    private MunicipioRepository repository;

    public List<MunicipioModel> getMunicipiops() {
        return repository.findAll();
    }

    public MunicipioModel saveMunicipio(MunicipioModel municipio) {
        return repository.save(municipio);
    }

    public Long getMunicipioNombre(String nombre) {
        return repository.findByNombre(nombre).getId();
    }

    public MunicipioModel getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Municipio no encontrado con id: " + id));
    }
}
