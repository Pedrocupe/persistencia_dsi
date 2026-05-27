package es.unican.dsi.proyectoPersonal.dao;

import es.unican.dsi.proyectoPersonal.model.Ciudadano;

public interface CiudadanoDao {
    void insertar(Ciudadano ciudadano);
    Ciudadano obtenerCiudadanoConReportes(String id);
}
