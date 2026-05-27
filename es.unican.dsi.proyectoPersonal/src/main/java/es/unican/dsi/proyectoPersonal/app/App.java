package es.unican.dsi.proyectoPersonal.app;

import es.unican.dsi.proyectoPersonal.dao.*;
import es.unican.dsi.proyectoPersonal.model.Ciudadano;
import es.unican.dsi.proyectoPersonal.model.Incidencia;
import java.util.List;

public class App {
    public static void main(String[] args) {
        CiudadanoDao ciudadanoDao = new CiudadanoDaoImpl();
        IncidenciaDao incidenciaDao = new IncidenciaDaoImpl();

        System.out.println("--- INICIANDO PRUEBAS MYBATIS ---");

        // 1. Prueba de Inserción (CRUD Básico)
        Ciudadano nuevo = new Ciudadano();
        nuevo.setIdCiudadano("ciu999");
        nuevo.setNombre("Pedro");
        nuevo.setApellido1("Cuesta");
        nuevo.setDniCiudadano("12345678Z");
        nuevo.setTelefono("600123456");
        nuevo.setEmail("pedro@email.com");
        nuevo.setContrasena("secreta123"); 
        
        System.out.println("1. Insertando ciudadano...");
        try {
            ciudadanoDao.insertar(nuevo);
            System.out.println("-> Ciudadano insertado con éxito.");
        } catch (Exception e) {
            System.out.println("-> Nota: Si ya existe, dará error de PK. Mensaje: " + e.getMessage());
        }

        // 2. Prueba del Buscador Avanzado (Nivel 3 - SQL Dinámico)
        System.out.println("\n2. Probando buscador dinámico (proyectoPersonal con la palabra 'bache')...");
        List<Incidencia> resultados = incidenciaDao.buscarDinamico(null, "bache");
        System.out.println("-> Se encontraron " + resultados.size() + " proyectoPersonal.");
        for (Incidencia i : resultados) {
            System.out.println("   - [" + i.getIdIncidencia() + "] " + i.getDescripcion());
        }

        // 3. Prueba de relación 1:N (Nivel 2)
        // Ojo: Cambia 'ciu000000000001' por un ID que sepas que tiene proyectoPersonal en tu BD
        System.out.println("\n3. Cargando ciudadano y su historial de reportes (1:N)...");
        Ciudadano cCompleto = ciudadanoDao.obtenerCiudadanoConReportes("ciu000000000001");
        
        if (cCompleto != null) {
            System.out.println("-> Ciudadano: " + cCompleto.getNombre() + " " + cCompleto.getApellido1());
            System.out.println("-> Número de reportes realizados: " + cCompleto.getReportes().size());
            for (Incidencia i : cCompleto.getReportes()) {
                System.out.println("   * " + i.getDescripcion());
            }
        } else {
            System.out.println("-> No se encontró el ciudadano especificado.");
        }
        
        System.out.println("\n--- PRUEBAS FINALIZADAS ---");
    }
}