package com.salesianostriana.dam.EjercicioEvaluacion.DTOs;

import com.salesianostriana.dam.EjercicioEvaluacion.Model.Ruta;

public class BusRouteResponseDto {

    private Long id;

    private String codigo;
    private String origen;
    private String destino;
    private int distancia;
    private double minutos;
    private String descripcion;
    private String urlRuta;

    public BusRouteResponseDto(Long id, String codigo, String origen, String destino, int distancia, double minutos, String descripcion, String urlRuta) {
    }

    public static BusRouteResponseDto fromEntity(Ruta r) {
        return new BusRouteResponseDto(
                r.getId(),
                r.getCodigo(),
                r.getOrigen(),
                r.getDestino(),
                r.getDistancia(),
                r.getMinutos(),
                r.getDescripcion(),
                r.getUrlRuta()
        );
    }
}

