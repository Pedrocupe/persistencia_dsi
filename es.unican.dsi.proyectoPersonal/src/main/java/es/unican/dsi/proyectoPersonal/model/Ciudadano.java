package es.unican.dsi.proyectoPersonal.model;

import java.util.List;

public class Ciudadano {
    private String idCiudadano;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String dniCiudadano;
    private String telefono;
    private String email;
    private String contrasena;
    
    // Relación 1:N - Un ciudadano tiene un historial de reportes
    private List<Incidencia> reportes;

    // Constructores
    public Ciudadano() {}

    // Getters y Setters
    public String getIdCiudadano() { return idCiudadano; }
    public void setIdCiudadano(String idCiudadano) { this.idCiudadano = idCiudadano; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido1() { return apellido1; }
    public void setApellido1(String apellido1) { this.apellido1 = apellido1; }

    public String getApellido2() { return apellido2; }
    public void setApellido2(String apellido2) { this.apellido2 = apellido2; }

    public String getDniCiudadano() { return dniCiudadano; }
    public void setDniCiudadano(String dniCiudadano) { this.dniCiudadano = dniCiudadano; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public List<Incidencia> getReportes() { return reportes; }
    public void setReportes(List<Incidencia> reportes) { this.reportes = reportes; }
}