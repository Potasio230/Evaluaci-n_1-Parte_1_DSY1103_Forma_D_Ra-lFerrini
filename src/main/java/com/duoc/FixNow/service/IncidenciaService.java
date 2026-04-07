package com.duoc.FixNow.service;


import com.duoc.FixNow.model.Incidencia;
import com.duoc.FixNow.repository.IncidenciaRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class IncidenciaService {

    //Instancia
    private final IncidenciaRepository incidenciaRepository;

    //Constructor
    public IncidenciaService(IncidenciaRepository incidenciaRepository) {
        this.incidenciaRepository = incidenciaRepository;
    }

    //Listar
    public List<Incidencia> listar(){
        return incidenciaRepository.findAll();
    }

    //Buscar por id
    public Incidencia buscarPorId(Integer id){
        Optional<Incidencia> incidencia = incidenciaRepository.findById(id);
        return incidencia.orElse(null);
    }

    //Buscar por estado
    public List<Incidencia> buscarPorEstado(boolean estado){
        return incidenciaRepository.findByEstado(estado);
    }

    //Crear
    public Incidencia guardar(Incidencia incidencia){
        return incidenciaRepository.save(incidencia);
    }

    //Actualizar
    public Incidencia actualizar(Integer id, Incidencia nueva){
        Incidencia i = incidenciaRepository.findById(id).orElse(null);

        if (i == null){
            return null;

        }

        i.setTitulo(nueva.getTitulo());
        i.setDescripcion(nueva.getDescripcion());
        i.setEstado(nueva.getEstado());
        i.setPrioridad(nueva.getPrioridad());
        i.setUsuarioReportante(nueva.getUsuarioReportante());
        i.setFecha(nueva.getFecha());

        return incidenciaRepository.save(i);
    }

    //Eliminar
    public void eliminar(Integer id){
        incidenciaRepository.deleteById(id);
    }

}
