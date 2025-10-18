package Comprar;

import java.util.ArrayList;
import java.util.Date;
import Herencia.Cliente;

public class Compra {
    private long id;
    private Date fecha;
    private float total;
    private String estado;

    // ===================== RELACIONES =====================
    private Cliente cliente; // Relación (* ── 1): Compra pertenece a un Cliente
    private ArrayList<LineaCompra> lineas; // Relación (1 ── *): Compra tiene muchas líneas
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public Compra(long id, Date fecha, float total, String estado) {
        this.id = id;
        this.fecha = fecha;
        this.total = total;
        this.estado = estado;
        this.lineas = new ArrayList<>();
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public float getTotal() { return total; }
    public void setTotal(float total) { this.total = total; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public ArrayList<LineaCompra> getLineas() { return lineas; }
    public void setLineas(ArrayList<LineaCompra> lineas) { this.lineas = lineas; }
    // =============================================================
}
