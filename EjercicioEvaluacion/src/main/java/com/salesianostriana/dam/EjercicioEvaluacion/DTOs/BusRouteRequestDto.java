package com.salesianostriana.dam.EjercicioEvaluacion.DTOs;

import com.salesianostriana.dam.EjercicioEvaluacion.Model.Ruta;

public class BusRouteRequestDto {

    private String codigo;
    private String origen;
    private String destino;
    private int distancia;
    private double minutos;
    private String descripcion;
    private String urlRuta;

    public Ruta toEntity() {
        return Ruta.builder()
                .codigo(codigo)
                .origen(origen)
                .destino(destino)
                .distancia(distancia)
                .minutos(minutos)
                .descripcion(descripcion)
                .urlRuta(urlRuta)
                .build();
    }
}
