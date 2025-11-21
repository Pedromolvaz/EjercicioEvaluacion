package com.salesianostriana.dam.EjercicioEvaluacion.Services;

import com.salesianostriana.dam.EjercicioEvaluacion.DTOs.BusRouteRequestDto;
import com.salesianostriana.dam.EjercicioEvaluacion.DTOs.BusRouteResponseDto;
import com.salesianostriana.dam.EjercicioEvaluacion.Model.Ruta;
import com.salesianostriana.dam.EjercicioEvaluacion.Repos.RutaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RutaService extends {

    private final RutaRepository repo;

    public RutaService(RutaRepository repo) {
        this.repo = repo;
    }

    public List<BusRouteResponseDto> todos() {
        return repo.findAll().stream().map(BusRouteResponseDto::fromEntity).toList();
    }

    public Optional<BusRouteResponseDto> buscar(Long id) {
        return repo.findById(id).map(BusRouteResponseDto::fromEntity);
    }

    public BusRouteResponseDto nueva(BusRouteRequestDto cmd) {
        return BusRouteResponseDto.fromEntity(repo.save(cmd.toEntity()));
    }

    public Optional<BusRouteResponseDto> editar(Long id, BusRouteRequestDto cmd) {
        return repo.findById(id).map(existing -> {
            Ruta actualizado = cmd.toEntity();
            actualizado.setId(id);
            //return BusRouteRequestDto.fromEntity(repo.save(actualizado));
        });
    }

    public boolean borrar(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
