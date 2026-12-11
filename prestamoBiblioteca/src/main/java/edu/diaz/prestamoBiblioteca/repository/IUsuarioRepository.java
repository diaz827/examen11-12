package edu.diaz.prestamoBiblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.diaz.prestamoBiblioteca.model.Usuario;

public interface IUsuarioRepository extends JpaRepository<Usuario,Long>{

}
