package Herencia;

import java.util.Date;
import Consejo.ConsejoSombrio;

public class AdministradorUsuario extends Usuario {
    private String nivelAcceso;

    // ===================== RELACIONES =====================
    private ConsejoSombrio consejo; // Relación (* ── 1): AdministradorUsuario pertenece a un ConsejoSombrio
    // ======================================================

    // ===================== CONSTRUCTOR =====================
    public AdministradorUsuario(String nombre, long id, String email, String passwordHash, String rol,
                                Date fechaIngreso, String estadoCuenta, String nivelAcceso) {
        super(nombre, id, email, passwordHash, rol, fechaIngreso, estadoCuenta);
        this.nivelAcceso = nivelAcceso;
    }
    // ======================================================

    // ===================== GETTERS Y SETTERS =====================
    public String getNivelAcceso() { return nivelAcceso; }
    public void setNivelAcceso(String nivelAcceso) { this.nivelAcceso = nivelAcceso; }

    public ConsejoSombrio getConsejo() { return consejo; }
    public void setConsejo(ConsejoSombrio consejo) { this.consejo = consejo; }
    // =============================================================
}
