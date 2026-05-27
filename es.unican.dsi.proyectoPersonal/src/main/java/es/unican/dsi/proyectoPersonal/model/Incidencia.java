package es.unican.dsi.proyectoPersonal.model;

import java.util.Date;

public class Incidencia {
    private String idIncidencia;
    private Date fechaHora;
    private String descripcion;
    private Double longitud;
    private Double latitud;
    private String direccionManual;

    // Relaciones (Foreign Keys convertidas a objetos Java)
    private Ciudadano ciudadano;
    private Categoria categoria;
    private Clasificacion clasificacion;

    // Constructores
    public Incidencia() {}

    // Getters y Setters
    public String getIdIncidencia() { return idIncidencia; }
    public void setIdIncidencia(String idIncidencia) { this.idIncidencia = idIncidencia; }

    public Date getFechaHora() { return fechaHora; }
    public void setFechaHora(Date fechaHora) { this.fechaHora = fechaHora; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Double getLongitud() { return longitud; }
    public void setLongitud(Double longitud) { this.longitud = longitud; }

    public Double getLatitud() { return latitud; }
    public void setLatitud(Double latitud) { this.latitud = latitud; }

    public String getDireccionManual() { return direccionManual; }
    public void setDireccionManual(String direccionManual) { this.direccionManual = direccionManual; }

    // Getters y Setters de Relaciones
    public Ciudadano getCiudadano() { return ciudadano; }
    public void setCiudadano(Ciudadano ciudadano) { this.ciudadano = ciudadano; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public Clasificacion getClasificacion() { return clasificacion; }
    public void setClasificacion(Clasificacion clasificacion) { this.clasificacion = clasificacion; }
}
