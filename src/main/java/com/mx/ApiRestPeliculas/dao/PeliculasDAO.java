package com.mx.ApiRestPeliculas.dao;
import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ApiRestPeliculas.model.Peliculas;


//Repositorios que vienen de Spring Data JPA
//1-- CrudRepository  --- Metodos del CRUD basico
//2-- JpaRepository --- Incluye los metodos del CRUD basico y la paginacion

public interface PeliculasDAO extends JpaRepository<Peliculas, Integer>{

}
