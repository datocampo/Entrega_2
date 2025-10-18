package Carro;

import java.util.ArrayList;
import java.util.Date;
import Herencia.Cliente;

public class Carrito {
    private long id;
    private Date fechaCreacion;

    // ===================== RELACIONES =====================
    private Cliente cliente; // Relación (1 ── 1): Carrito pertenece a un Cliente
    private ArrayList<LineaCarrito> lineas; // Relación (1 ── *): Carrito tiene muchas líneas de carrito
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public Carrito(long id, Date fechaCreacion) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
        this.lineas = new ArrayList<>();
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public ArrayList<LineaCarrito> getLineas() { return lineas; }
    public void setLineas(ArrayList<LineaCarrito> lineas) { this.lineas = lineas; }
    // =============================================================
}