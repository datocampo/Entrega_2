package Trabajadores;

import java.util.ArrayList;

public class Fabrica {
    private long id;
    private String pais;
    private String ciudad;
    private int capacidad;
    private String NivelAutomatizacion;

    // ===================== RELACIONES =====================
    private ArrayList<TrabajadorEsclavizado> trabajadores; // Relación (1 ── *): Fabrica tiene muchos TrabajadorEsclavizado
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public Fabrica(long id, String pais, String ciudad, int capacidad, String nivelAutomatizacion) {
        this.id = id;
        this.pais = pais;
        this.ciudad = ciudad;
        this.capacidad = capacidad;
        NivelAutomatizacion = nivelAutomatizacion;
        this.trabajadores = new ArrayList<>();
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public String getNivelAutomatizacion() { return NivelAutomatizacion; }
    public void setNivelAutomatizacion(String nivelAutomatizacion) { NivelAutomatizacion = nivelAutomatizacion; }

    public ArrayList<TrabajadorEsclavizado> getTrabajadores() { return trabajadores; }
    public void setTrabajadores(ArrayList<TrabajadorEsclavizado> trabajadores) { this.trabajadores = trabajadores; }
    // =============================================================
}
