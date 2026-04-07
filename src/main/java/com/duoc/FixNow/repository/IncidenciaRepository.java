package com.duoc.FixNow.repository;

import com.duoc.FixNow.model.Incidencia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IncidenciaRepository extends JpaRepository<Incidencia, Integer> {
    List<Incidencia> findByEstado(boolean estado);

}
