package Mercancia;

import java.util.ArrayList;
import java.util.Date;
import Comprar.LineaCompra;
import Herencia.AdministradorContenido;
import Herencia.DesarrolladorProducto;

public class Producto {
    private long id;
    private String nombre;
    private String descripcion;
    private float precio;
    private int stock;
    private Date fechaLanzamiento;

    // ===================== RELACIONES =====================
    private Categoria categoria; // Relación (* ── 1): Producto pertenece a una Categoria
    private ArrayList<LineaCompra> lineasCompra; // Relación (1 ── *): Producto aparece en muchas LineaCompra
    private ArrayList<AdministradorContenido> administradoresContenido; // Relación (* ── *): Producto asociado a muchos AdministradorContenido
    private ArrayList<DesarrolladorProducto> desarrolladores; // Relación (* ── *): Producto asociado a muchos DesarrolladorProducto
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public Producto(long id, String nombre, String descripcion, float precio, int stock, Date fechaLanzamiento) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.fechaLanzamiento = fechaLanzamiento;
        this.lineasCompra = new ArrayList<>();
        this.administradoresContenido = new ArrayList<>();
        this.desarrolladores = new ArrayList<>();
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public float getPrecio() { return precio; }
    public void setPrecio(float precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public Date getFechaLanzamiento() { return fechaLanzamiento; }
    public void setFechaLanzamiento(Date fechaLanzamiento) { this.fechaLanzamiento = fechaLanzamiento; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public ArrayList<LineaCompra> getLineasCompra() { return lineasCompra; }
    public void setLineasCompra(ArrayList<LineaCompra> lineasCompra) { this.lineasCompra = lineasCompra; }

    public ArrayList<AdministradorContenido> getAdministradoresContenido() { return administradoresContenido; }
    public void setAdministradoresContenido(ArrayList<AdministradorContenido> administradoresContenido) { this.administradoresContenido = administradoresContenido; }

    public ArrayList<DesarrolladorProducto> getDesarrolladores() { return desarrolladores; }
    public void setDesarrolladores(ArrayList<DesarrolladorProducto> desarrolladores) { this.desarrolladores = desarrolladores; }
    // =============================================================
}
