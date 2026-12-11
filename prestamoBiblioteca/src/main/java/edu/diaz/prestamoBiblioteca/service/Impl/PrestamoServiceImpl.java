package edu.diaz.prestamoBiblioteca.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.diaz.prestamoBiblioteca.repository.ILibroRepository;
import edu.diaz.prestamoBiblioteca.repository.IPrestamoRepository;
import edu.diaz.prestamoBiblioteca.repository.IUsuarioRepository;
import edu.diaz.prestamoBiblioteca.service.Interface.IPrestamoService;

@Service
public class PrestamoServiceImpl implements IPrestamoService{

    @Autowired
    private IUsuarioRepository UsuarioRepo; 

    @Autowired
    private IPrestamoRepository PrestamosRepo; 

    @Autowired
    private ILibroRepository LibroRepo; 

}
