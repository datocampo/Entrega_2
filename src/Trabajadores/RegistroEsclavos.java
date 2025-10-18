package Trabajadores;

import java.util.ArrayList;
import Herencia.Dueña;

public class RegistroEsclavos {
    private String ultimoAcceso;
    private String nivelCifrado;

    // ===================== RELACIONES =====================
    private Dueña duena; // Relación (* ── 1): RegistroEsclavos pertenece a una Dueña
    private ArrayList<TrabajadorEsclavizado> trabajadores; // Relación (1 ── *): RegistroEsclavos contiene muchos TrabajadorEsclavizado
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public RegistroEsclavos(String ultimoAcceso, String nivelCifrado) {
        this.ultimoAcceso = ultimoAcceso;
        this.nivelCifrado = nivelCifrado;
        this.trabajadores = new ArrayList<>();
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public String getUltimoAcceso() { return ultimoAcceso; }
    public void setUltimoAcceso(String ultimoAcceso) { this.ultimoAcceso = ultimoAcceso; }

    public String getNivelCifrado() { return nivelCifrado; }
    public void setNivelCifrado(String nivelCifrado) { this.nivelCifrado = nivelCifrado; }

    public Dueña getDuena() { return duena; }
    public void setDuena(Dueña duena) { this.duena = duena; }

    public ArrayList<TrabajadorEsclavizado> getTrabajadores() { return trabajadores; }
    public void setTrabajadores(ArrayList<TrabajadorEsclavizado> trabajadores) { this.trabajadores = trabajadores; }
    // =============================================================
}
