package Carro;

import Mercancia.Producto;

public class LineaCarrito {
    private int cantidad;
    private float subtotal;

    // ===================== RELACIONES =====================
    private Carrito carrito; // Relación (1 ── *): muchas líneas pertenecen a un Carrito
    private Producto producto; // Relación (* ── 1): cada línea está asociada a un Producto
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public LineaCarrito(int cantidad, float subtotal) {
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public float getSubtotal() { return subtotal; }
    public void setSubtotal(float subtotal) { this.subtotal = subtotal; }

    public Carrito getCarrito() { return carrito; }
    public void setCarrito(Carrito carrito) { this.carrito = carrito; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    // =============================================================
}
