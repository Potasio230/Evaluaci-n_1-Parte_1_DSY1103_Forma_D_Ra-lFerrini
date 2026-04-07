package com.duoc.FixNow.controller;

import com.duoc.FixNow.model.Incidencia;
import com.duoc.FixNow.service.IncidenciaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/incidencias")
public class IncidenciaController {

    private final IncidenciaService incidenciaService;

    public IncidenciaController(IncidenciaService incidenciaService){
        this.incidenciaService = incidenciaService;
    }

    //Listar
    @GetMapping
    public ResponseEntity<List<Incidencia>> listar(){
        List<Incidencia> incidencias = incidenciaService.listar();
        return ResponseEntity.ok(incidencias);
    }

    //Buscar por id
    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Integer id){
        Incidencia incidencia = incidenciaService.buscarPorId(id);

        if (incidencia == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID NO ENCONTRADO"); //ERROR 404

        }
        return  ResponseEntity.ok(incidencia);
    }

    //Buscar por estado
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Incidencia>> buscarPorEstado(@PathVariable boolean estado) {
        List<Incidencia> lista = incidenciaService.buscarPorEstado(estado);
        return ResponseEntity.ok(lista);
    }

    //Crear incidencia
    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Incidencia incidencia){

        if (incidencia.getTitulo() == null||
        incidencia.getDescripcion() == null||
        incidencia.getEstado() == null||
        incidencia.getPrioridad() == null||
        incidencia.getUsuarioReportante() == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Datos inválidos"); //ERROR 400
        }
        Incidencia nueva = incidenciaService.guardar(incidencia);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    //Actualizar estado
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Incidencia incidencia){
        Incidencia actualizada = incidenciaService.actualizar(id, incidencia);

        if (actualizada == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Incidencia no encontrada"); //ERROR 404
        }
        return ResponseEntity.ok(actualizada);


    }

    //Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id){
        incidenciaService.eliminar(id);
        return ResponseEntity.ok("Incidencia eliminada");
    }
}
