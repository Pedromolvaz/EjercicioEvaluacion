package com.salesianostriana.dam.EjercicioEvaluacion.Controller;

import com.salesianostriana.dam.EjercicioEvaluacion.DTOs.BusRouteRequestDto;
import com.salesianostriana.dam.EjercicioEvaluacion.DTOs.BusRouteResponseDto;
import com.salesianostriana.dam.EjercicioEvaluacion.Model.Ruta;
import com.salesianostriana.dam.EjercicioEvaluacion.Services.RutaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Controller
@RequestMapping("ruta")
public class RutaController {

    private final RutaService servicio;

    public RutaController(RutaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/")
    public List<BusRouteResponseDto> listar() {
        return servicio.todos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BusRouteResponseDto> buscar(@PathVariable Long id) {
        return servicio.buscar(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/")
    public BusRouteResponseDto crear(@RequestBody BusRouteRequestDto cmd) {
        return servicio.nueva(cmd);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BusRouteResponseDto> editar(@PathVariable Long id, @RequestBody BusRouteRequestDto cmd) {
        return servicio.editar(id, cmd)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        return servicio.borrar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
