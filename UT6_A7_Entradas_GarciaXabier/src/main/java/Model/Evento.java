package Model;

import java.util.Date;

public class Evento {

    private String id ;
    private String nombre ;
    private String descripcion ;
    private double precioBase ;
    private  int aforoTotal ;
    private int plazasDisponibles ;
    private String categoria ;
    private Date fecha ;

    public Evento(){

    }
    public Evento( String nombre, String descripcion, double precioBase, int aforoTotal,  String categoria, Date fecha) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioBase = precioBase;
        this.aforoTotal = aforoTotal;
        this.plazasDisponibles = aforoTotal;
        this.categoria = categoria;
        this.fecha = fecha;
    }

    public Evento(String id, String nombre, String descripcion, double precioBase, int aforoTotal,  String categoria, Date fecha) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioBase = precioBase;
        this.aforoTotal = aforoTotal;
        this.plazasDisponibles = aforoTotal;
        this.categoria = categoria;
        this.fecha = fecha;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public int getAforoTotal() {
        return aforoTotal;
    }

    public void setAforoTotal(int aforoTotal) {
        this.aforoTotal = aforoTotal;
    }

    public int getPlazasDisponibles() {
        return plazasDisponibles;
    }

    public void setPlazasDisponibles(int plazasDisponibles) {
        this.plazasDisponibles = plazasDisponibles;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}
