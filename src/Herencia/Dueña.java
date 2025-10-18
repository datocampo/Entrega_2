package Herencia;

import java.util.ArrayList;
import java.util.Date;
import Trabajadores.RegistroEsclavos;

public class Dueña extends Usuario {
    private int claveMaestra;
    private Date fechaCoronacion;

    // ===================== RELACIONES =====================
    private ArrayList<RegistroEsclavos> registros; // Relación (1 ── *): Dueña controla muchos RegistroEsclavos
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public Dueña(String nombre, long id, String email, String passwordHash, String rol,
                 Date fechaIngreso, String estadoCuenta, int claveMaestra, Date fechaCoronacion) {
        super(nombre, id, email, passwordHash, rol, fechaIngreso, estadoCuenta);
        this.claveMaestra = claveMaestra;
        this.fechaCoronacion = fechaCoronacion;
        this.registros = new ArrayList<>();
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public int getClaveMaestra() { return claveMaestra; }
    public void setClaveMaestra(int claveMaestra) { this.claveMaestra = claveMaestra; }

    public Date getFechaCoronacion() { return fechaCoronacion; }
    public void setFechaCoronacion(Date fechaCoronacion) { this.fechaCoronacion = fechaCoronacion; }

    public ArrayList<RegistroEsclavos> getRegistros() { return registros; }
    public void setRegistros(ArrayList<RegistroEsclavos> registros) { this.registros = registros; }
    // =============================================================
}
