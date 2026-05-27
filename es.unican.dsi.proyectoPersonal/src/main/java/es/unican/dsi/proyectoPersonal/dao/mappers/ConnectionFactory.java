package es.unican.dsi.proyectoPersonal.dao.mappers;

import java.io.Reader;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

public class ConnectionFactory {

	private static SqlSessionFactory factory;

	static {
		try {
			// la factoria se crea en base a los datos del fichero de configuracion
			Reader reader = Resources.getResourceAsReader("configuracionIbatis.xml");
			factory = new SqlSessionFactoryBuilder().build(reader);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static SqlSessionFactory getFactory() {
		return factory;
	}
}