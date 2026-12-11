package edu.diaz.prestamoBiblioteca.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "prestamos")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private LocalDate fecha;

    @Column
    private int dias;

    @ManyToOne(fetch = FetchType.LAZY)
    private Usuario usuarios_id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Libro libros_id;

    public Prestamo() {
    }

    public Prestamo(LocalDate fecha, int dias) {
        this.fecha = fecha;
        this.dias = dias;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public Usuario getUsuario() {
        return usuarios_id;
    }

    public void setUsuario(Usuario usuario) {
        this.usuarios_id = usuario;
    }

    public Libro getLibro() {
        return libros_id;
    }

    public void setLibro(Libro libro) {
        this.libros_id = libro;
    }

    
    
}
