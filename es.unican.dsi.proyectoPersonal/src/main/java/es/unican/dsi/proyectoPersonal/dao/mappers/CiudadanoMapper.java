package es.unican.dsi.proyectoPersonal.dao.mappers;

import es.unican.dsi.proyectoPersonal.model.Ciudadano;

public interface CiudadanoMapper {
    // Nivel 1: CRUD básico
    void insertCiudadano(Ciudadano ciudadano);
    
    // Nivel 2: Relación 1:N (Carga un ciudadano con sus incidencias)
    Ciudadano selectCiudadanoConReportes(String id);
}
