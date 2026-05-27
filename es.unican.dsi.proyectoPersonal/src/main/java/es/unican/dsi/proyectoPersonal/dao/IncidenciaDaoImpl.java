package es.unican.dsi.proyectoPersonal.dao;

import es.unican.dsi.proyectoPersonal.dao.mappers.IncidenciaMapper;
import es.unican.dsi.proyectoPersonal.model.Incidencia;
import org.apache.ibatis.session.SqlSession;
import es.unican.dsi.proyectoPersonal.dao.mappers.ConnectionFactory;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IncidenciaDaoImpl implements IncidenciaDao {

    @Override
    public void eliminar(String id) {
        SqlSession session = ConnectionFactory.getFactory().openSession();
        try {
            IncidenciaMapper mapper = session.getMapper(IncidenciaMapper.class);
            mapper.deleteIncidencia(id);
            session.commit();
        } finally {
            session.close();
        }
    }

    @Override
    public List<Incidencia> buscarDinamico(String idCiudadano, String texto) {
        SqlSession session = ConnectionFactory.getFactory().openSession();
        try {
            IncidenciaMapper mapper = session.getMapper(IncidenciaMapper.class);
            
            // Preparamos el mapa de parámetros para el SQL Dinámico
            Map<String, Object> filtros = new HashMap<>();
            filtros.put("idCiudadano", idCiudadano);
            filtros.put("texto", texto);
            
            return mapper.buscarIncidenciasDinamico(filtros);
        } finally {
            session.close();
        }
    }
}