/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author HP
 */
public class Libro {
     private int idLibro;
    private String isbn;
    private String titulo;
    private String autor;
    private CategoriaLibro categoria;
    private int stockDisponible;

    public Libro() {}

    public Libro(String isbn, String titulo, String autor, CategoriaLibro categoria, int stockDisponible) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.stockDisponible = stockDisponible;
    }

    public Libro(int idLibro, String isbn, String titulo, String autor, CategoriaLibro categoria, int stockDisponible) {
        this.idLibro = idLibro;
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.stockDisponible = stockDisponible;
    }

    public int getIdLibro() { return idLibro; }
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public CategoriaLibro getCategoria() { return categoria; }
    public void setCategoria(CategoriaLibro categoria) { this.categoria = categoria; }

    public int getStockDisponible() { return stockDisponible; }
    public void setStockDisponible(int stockDisponible) { this.stockDisponible = stockDisponible; }

    @Override
    public String toString() {
        return String.format("ID:%-3d | ISBN: %-13s | %-28s | Autor: %-18s | Cat: %-12s | Stock: %d",
                idLibro, isbn, titulo, autor, categoria, stockDisponible);
    } 
}
