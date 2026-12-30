/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author HP
 */
public class Contacto {
    private int idContacto;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private CategoriaContacto categoria;
    private boolean favorito;

    private Contacto(Builder builder) {
        this.idContacto = builder.idContacto;
        this.nombre = builder.nombre;
        this.apellido = builder.apellido;
        this.telefono = builder.telefono;
        this.correo = builder.correo;
        this.categoria = builder.categoria;
        this.favorito = builder.favorito;
    }

    public int getIdContacto() { return idContacto; }
    public void setIdContacto(int idContacto) { this.idContacto = idContacto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public CategoriaContacto getCategoria() { return categoria; }
    public void setCategoria(CategoriaContacto categoria) { this.categoria = categoria; }

    public boolean isFavorito() { return favorito; }
    public void setFavorito(boolean favorito) { this.favorito = favorito; }

    @Override
    public String toString() {
        String fav = favorito ? "[FAV]" : "     ";
        return String.format("%s ID:%-3d | %-22s | Tel: %-12s | %-22s | Cat: %s",
                fav, idContacto, nombre + " " + apellido, telefono,
                (correo != null && !correo.isEmpty() ? correo : "Sin correo"), categoria);
    }

    public static class Builder {
        private int idContacto;
        private String nombre;
        private String apellido;
        private String telefono;
        private String correo = "";
        private CategoriaContacto categoria = CategoriaContacto.PERSONAL;
        private boolean favorito = false;

        public Builder idContacto(int idContacto) {
            this.idContacto = idContacto;
            return this;
        }

        public Builder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public Builder apellido(String apellido) {
            this.apellido = apellido;
            return this;
        }

        public Builder telefono(String telefono) {
            this.telefono = telefono;
            return this;
        }

        public Builder correo(String correo) {
            this.correo = correo;
            return this;
        }

        public Builder categoria(CategoriaContacto categoria) {
            this.categoria = categoria;
            return this;
        }

        public Builder favorito(boolean favorito) {
            this.favorito = favorito;
            return this;
        }

        public Contacto build() {
            return new Contacto(this);
        }
    }
}
