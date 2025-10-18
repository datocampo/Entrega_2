package Comprar;

import Mercancia.Producto;

public class LineaCompra {
    private int cantidad;
    private float precioUnidad;
    private float subTotal;

    // ===================== RELACIONES =====================
    private Compra compra; // Relación (* ── 1): Línea pertenece a una Compra
    private Producto producto; // Relación (* ── 1): Línea está asociada a un Producto
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public LineaCompra(int cantidad, float precioUnidad, float subTotal) {
        this.cantidad = cantidad;
        this.precioUnidad = precioUnidad;
        this.subTotal = subTotal;
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public float getPrecioUnidad() { return precioUnidad; }
    public void setPrecioUnidad(float precioUnidad) { this.precioUnidad = precioUnidad; }

    public float getSubTotal() { return subTotal; }
    public void setSubTotal(float subTotal) { this.subTotal = subTotal; }

    public Compra getCompra() { return compra; }
    public void setCompra(Compra compra) { this.compra = compra; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    // =============================================================
}

