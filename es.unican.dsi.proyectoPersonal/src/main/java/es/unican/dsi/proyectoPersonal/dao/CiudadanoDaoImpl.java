package es.unican.dsi.proyectoPersonal.dao;

import es.unican.dsi.proyectoPersonal.dao.mappers.CiudadanoMapper;
import es.unican.dsi.proyectoPersonal.model.Ciudadano;
import org.apache.ibatis.session.SqlSession;
// Asumo que tienes ConnectionFactory del prototipo del profesor
import es.unican.dsi.proyectoPersonal.dao.mappers.ConnectionFactory; 

public class CiudadanoDaoImpl implements CiudadanoDao {

    @Override
    public void insertar(Ciudadano ciudadano) {
        SqlSession session = ConnectionFactory.getFactory().openSession();
        try {
            CiudadanoMapper mapper = session.getMapper(CiudadanoMapper.class);
            mapper.insertCiudadano(ciudadano);
            session.commit(); // Obligatorio para guardar los cambios
        } finally {
            session.close();
        }
    }

    @Override
    public Ciudadano obtenerCiudadanoConReportes(String id) {
        SqlSession session = ConnectionFactory.getFactory().openSession();
        try {
            CiudadanoMapper mapper = session.getMapper(CiudadanoMapper.class);
            return mapper.selectCiudadanoConReportes(id);
        } finally {
            session.close();
        }
    }
}
