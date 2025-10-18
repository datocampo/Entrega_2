package Mercancia;

import java.util.ArrayList;

public class Categoria {
    private long id;
    private String nombre;
    private String descripcion;

    // ===================== RELACIONES =====================
    private ArrayList<Producto> productos; // Relación (1 ── *): Categoria agrupa muchos Producto
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public Categoria(long id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.productos = new ArrayList<>();
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public ArrayList<Producto> getProductos() { return productos; }
    public void setProductos(ArrayList<Producto> productos) { this.productos = productos; }
    // =============================================================
}
