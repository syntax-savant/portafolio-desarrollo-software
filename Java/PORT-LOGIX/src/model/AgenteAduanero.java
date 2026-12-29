package model;

public class AgenteAduanero {

    private String dniRuc;
    private String nombre;

    public AgenteAduanero(String dniRuc, String nombre) {
        this.dniRuc = dniRuc;
        this.nombre = nombre;
    }

    public String getDniRuc() {
        return dniRuc;
    }

    public String getNombre() {
        return nombre;
    }
}
