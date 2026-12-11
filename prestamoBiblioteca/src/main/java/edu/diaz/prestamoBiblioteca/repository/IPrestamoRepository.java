package edu.diaz.prestamoBiblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.diaz.prestamoBiblioteca.model.Prestamo;


public interface IPrestamoRepository extends JpaRepository<Prestamo, Long>{

}
