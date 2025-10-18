package Trabajadores;

import java.util.Date;

public class TrabajadorEsclavizado {
    private long id;
    private String nombre;
    private String paisOrigen;
    private int edad;
    private Date fechaCaptura;
    private String salud;
    private String asignado;

    // ===================== RELACIONES =====================
    private Fabrica fabrica; // Relación (* ── 1): TrabajadorEsclavizado está asignado a una Fabrica
    private RegistroEsclavos registro; // Relación (* ── 1): TrabajadorEsclavizado figura en un RegistroEsclavos
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public TrabajadorEsclavizado(long id, String nombre, String paisOrigen, int edad, Date fechaCaptura, String salud, String asignado) {
        this.id = id;
        this.nombre = nombre;
        this.paisOrigen = paisOrigen;
        this.edad = edad;
        this.fechaCaptura = fechaCaptura;
        this.salud = salud;
        this.asignado = asignado;
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPaisOrigen() { return paisOrigen; }
    public void setPaisOrigen(String paisOrigen) { this.paisOrigen = paisOrigen; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public Date getFechaCaptura() { return fechaCaptura; }
    public void setFechaCaptura(Date fechaCaptura) { this.fechaCaptura = fechaCaptura; }

    public String getSalud() { return salud; }
    public void setSalud(String salud) { this.salud = salud; }

    public String getAsignado() { return asignado; }
    public void setAsignado(String asignado) { this.asignado = asignado; }

    public Fabrica getFabrica() { return fabrica; }
    public void setFabrica(Fabrica fabrica) { this.fabrica = fabrica; }

    public RegistroEsclavos getRegistro() { return registro; }
    public void setRegistro(RegistroEsclavos registro) { this.registro = registro; }
    // =============================================================
}
