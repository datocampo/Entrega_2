package Herencia;

import java.util.ArrayList;
import java.util.Date;
import Carro.Carrito;
import Mercancia.MetodoPago;
import Comprar.Compra;

public class Cliente extends Usuario {
    private String direccionEnvio;
    private String telefono;
    private String metodoPago;

    // ===================== RELACIONES =====================
    private Carrito carrito; // Relación (1 ── 1): Cliente tiene un Carrito
    private ArrayList<MetodoPago> metodosPago; // Relación (1 ── *): Cliente tiene varios métodos de pago
    private ArrayList<Compra> compras; // Relación (1 ── *): Cliente puede tener varias compras
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public Cliente(String nombre, long id, String email, String passwordHash, String rol, Date fechaIngreso,
                   String estadoCuenta, String direccionEnvio, String telefono, String metodoPago) {
        super(nombre, id, email, passwordHash, rol, fechaIngreso, estadoCuenta);
        this.direccionEnvio = direccionEnvio;
        this.telefono = telefono;
        this.metodoPago = metodoPago;
        this.metodosPago = new ArrayList<>();
        this.compras = new ArrayList<>();
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public Carrito getCarrito() { return carrito; }
    public void setCarrito(Carrito carrito) { this.carrito = carrito; }

    public ArrayList<MetodoPago> getMetodosPago() { return metodosPago; }
    public void setMetodosPago(ArrayList<MetodoPago> metodosPago) { this.metodosPago = metodosPago; }

    public ArrayList<Compra> getCompras() { return compras; }
    public void setCompras(ArrayList<Compra> compras) { this.compras = compras; }
    // =============================================================
}
