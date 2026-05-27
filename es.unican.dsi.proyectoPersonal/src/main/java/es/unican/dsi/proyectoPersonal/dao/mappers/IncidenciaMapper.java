package es.unican.dsi.proyectoPersonal.dao.mappers;

import es.unican.dsi.proyectoPersonal.model.Incidencia;
import java.util.List;
import java.util.Map;

public interface IncidenciaMapper {
    void deleteIncidencia(String id);
    
    // Nivel 3: El extra de SQL Dinámico para el buscador
    List<Incidencia> buscarIncidenciasDinamico(Map<String, Object> filtros);
}
