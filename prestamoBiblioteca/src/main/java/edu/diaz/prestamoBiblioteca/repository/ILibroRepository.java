package edu.diaz.prestamoBiblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.diaz.prestamoBiblioteca.model.Libro;

public interface ILibroRepository extends JpaRepository<Libro, Long>{

}
