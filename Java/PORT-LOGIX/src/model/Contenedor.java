package model;

public class Contenedor {

    private String codigo;
    private int peso;

    public Contenedor(String codigo, int peso) {

        this.codigo = codigo;
        this.peso = peso;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getPeso() {
        return peso;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    @Override
    public String toString() {
        return codigo + " - " + peso;
    }

}
