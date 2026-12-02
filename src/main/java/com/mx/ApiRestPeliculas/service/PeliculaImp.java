package com.mx.ApiRestPeliculas.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestPeliculas.dao.PeliculasDAO;
import com.mx.ApiRestPeliculas.model.Peliculas;


@Service
public class PeliculaImp implements PeliculaServ{

	// Inyeccion de dependencia: 1---Autowired---2---Por constructor---3---Por set
	
	//@Autowired permite un mejor control de los objetos que se inicializan
	
	@Autowired
	PeliculasDAO peliculasDAO;
	
	@Transactional(readOnly = true)     
	//  ReadOnly true = Que sea de solo lectura, es decir, no escribira valores en la tabla
	@Override
	public List<Peliculas> mostrar() {
		// TODO Auto-generated method stub
		return peliculasDAO.findAll();
	}

	@Transactional
	@Override
	public boolean guardar(Peliculas pelicula) {
		// TODO Auto-generated method stub
		for(Peliculas i : peliculasDAO.findAll()) {
			if (i.getNombre().toUpperCase().equals(pelicula.getNombre().toUpperCase())) {
				return true;
			}
		}
		peliculasDAO.save(pelicula);
		return false;
	}

	@Transactional(readOnly = true)
	@Override
	public Peliculas buscar(Integer idPelicula) {
		// TODO Auto-generated method stub
		return peliculasDAO.findById(idPelicula).orElse(null);
	}

	@Transactional
	@Override
	public boolean editar(Peliculas pelicula) {
		// TODO Auto-generated method stub
		if(buscar(pelicula.getIdPelicula()) != null) {
			peliculasDAO.save(pelicula);
			return true;
		}
		return false;
	}

	// Validar que el id exista
	@Transactional
	@Override
	public boolean eliminar(Integer idPelicula) {
		// TODO Auto-generated method stub
		if(buscar(idPelicula)!= null) {
			peliculasDAO.deleteById(idPelicula);
			return true;
		}
		else
			return false;
	}

}
