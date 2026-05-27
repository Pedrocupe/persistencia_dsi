package es.unican.dsi.proyectoPersonal.dao;

import es.unican.dsi.proyectoPersonal.model.Incidencia;
import java.util.List;

public interface IncidenciaDao {
    void eliminar(String id);
    List<Incidencia> buscarDinamico(String idCiudadano, String texto);
}