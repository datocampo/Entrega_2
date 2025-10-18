package Consejo;

import java.util.ArrayList;
import Herencia.AdministradorContenido;
import Herencia.AdministradorUsuario;

public class ConsejoSombrio {
    private long id;
    private String nombreClave;

    // ===================== RELACIONES =====================
    private ArrayList<AdministradorContenido> administradoresContenido; // Relación (1 ── *): ConsejoSombrio agrupa muchos AdministradorContenido
    private ArrayList<AdministradorUsuario> administradoresUsuario; // Relación (1 ── *): ConsejoSombrio agrupa muchos AdministradorUsuario
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public ConsejoSombrio(long id, String nombreClave) {
        this.id = id;
        this.nombreClave = nombreClave;
        this.administradoresContenido = new ArrayList<>();
        this.administradoresUsuario = new ArrayList<>();
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getNombreClave() { return nombreClave; }
    public void setNombreClave(String nombreClave) { this.nombreClave = nombreClave; }

    public ArrayList<AdministradorContenido> getAdministradoresContenido() { return administradoresContenido; }
    public void setAdministradoresContenido(ArrayList<AdministradorContenido> administradoresContenido) { this.administradoresContenido = administradoresContenido; }

    public ArrayList<AdministradorUsuario> getAdministradoresUsuario() { return administradoresUsuario; }
    public void setAdministradoresUsuario(ArrayList<AdministradorUsuario> administradoresUsuario) { this.administradoresUsuario = administradoresUsuario; }
    // =============================================================
}
