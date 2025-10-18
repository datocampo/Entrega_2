package Herencia;

import java.util.ArrayList;
import java.util.Date;
import Consejo.ConsejoSombrio;
import Mercancia.Producto;

public class AdministradorContenido extends Usuario {
    private String perimisoEdicion;

    // ===================== RELACIONES =====================
    private ConsejoSombrio consejo; // Relación (* ── 1): AdministradorContenido pertenece a un ConsejoSombrio
    private ArrayList<Producto> productos; // Relación (* ── *): AdministradorContenido gestiona muchos Producto
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public AdministradorContenido(String nombre, long id, String email, String passwordHash, String rol,
                                  Date fechaIngreso, String estadoCuenta, String perimisoEdicion) {
        super(nombre, id, email, passwordHash, rol, fechaIngreso, estadoCuenta);
        this.perimisoEdicion = perimisoEdicion;
        this.productos = new ArrayList<>();
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public String getPerimisoEdicion() { return perimisoEdicion; }
    public void setPerimisoEdicion(String perimisoEdicion) { this.perimisoEdicion = perimisoEdicion; }

    public ConsejoSombrio getConsejo() { return consejo; }
    public void setConsejo(ConsejoSombrio consejo) { this.consejo = consejo; }

    public ArrayList<Producto> getProductos() { return productos; }
    public void setProductos(ArrayList<Producto> productos) { this.productos = productos; }
    // =============================================================
}

