package Herencia;

import java.util.ArrayList;
import java.util.Date;
import Mercancia.Producto;

public class DesarrolladorProducto extends Usuario {
    private String especialidad;

    // ===================== RELACIONES =====================
    private ArrayList<Producto> productos; // Relación (* ── *): DesarrolladorProducto participa en muchos Producto
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public DesarrolladorProducto(String nombre, long id, String email, String passwordHash, String rol,
                                 Date fechaIngreso, String estadoCuenta, String especialidad) {
        super(nombre, id, email, passwordHash, rol, fechaIngreso, estadoCuenta);
        this.especialidad = especialidad;
        this.productos = new ArrayList<>();
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public ArrayList<Producto> getProductos() { return productos; }
    public void setProductos(ArrayList<Producto> productos) { this.productos = productos; }
    // =============================================================
}
