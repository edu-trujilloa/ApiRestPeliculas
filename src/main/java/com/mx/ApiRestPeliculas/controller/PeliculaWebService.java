package com.mx.ApiRestPeliculas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestPeliculas.model.Peliculas;
import com.mx.ApiRestPeliculas.service.PeliculaImp;

@RestController
@RequestMapping(path = "api/v1")
@CrossOrigin
public class PeliculaWebService {
	
	
	// @RestController Permite marcar como controlador de solicitudes 
	// para indicarle que va a ser un WebServices de tipo REST
	
	// @RequestMapping Es para formar los recursos o las URL. Es soportado
	// a nivel de clase y a nivel de metodo
	
	// @CrossOrigin es por seguridad para que nuestra aplicacion no sea bloqueada
	// por el navegador
	
	@Autowired
	PeliculaImp peliculaImp;
	
	// Probar si los servicios funcionan
	
	// Crear las peticiones o solicitudes : get , post, put, delete
	
	// Fromar la URL porque estamos utilizando el protocolo HTTP:
	// urlServidorLocal/pathClase/pathMetodo

	//http://localhost:9000/api/v1/mostrar
	@GetMapping(path = "mostrar")
	public List<Peliculas> mostrar(){
		return peliculaImp.mostrar();
	}
	
	//http://localhost:9000/api/v1/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Peliculas pelicula){
		try {
			boolean response = peliculaImp.guardar(pelicula);
			if(response == true) {
				return new ResponseEntity<String>("Esa pelicula ya existe, intente"
						+ "con otra.", HttpStatus.OK);
			}
			else {
				return new ResponseEntity<Peliculas>(pelicula, HttpStatus.CREATED);
			}
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al guardar pelicula " + 
					e.getMessage(), HttpStatus.OK);
		}
	}
	
	
	//http://localhost:9000/api/v1/buscar
	@PostMapping(path = "buscar")
	public ResponseEntity<?> buscar(@RequestBody Peliculas pelicula){
		Peliculas peliculaEncon = peliculaImp.buscar(pelicula.getIdPelicula());
		
		if (peliculaEncon == null) {
			return new ResponseEntity<String>("No existe la pelicula con ese id", HttpStatus.OK);
		}
		else {
			return new ResponseEntity<Peliculas>(peliculaEncon, HttpStatus.OK);
		}
	}
		
	//http://localhost:9000/api/v1/buscar
	@PutMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody Peliculas pelicula){
		try {
			boolean response = peliculaImp.editar(pelicula);
			if(response == false)
				return new ResponseEntity<String>("No existe ese "
						+ "registro para editar", HttpStatus.OK);
			else
				return new ResponseEntity<Peliculas>(pelicula, HttpStatus.CREATED);
			
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al guardar pelicula " + 
					e.getMessage(), HttpStatus.OK);
		}
	}
	
	//http://localhost:9000/api/v1/eliminar/{idPelicula}
	@DeleteMapping(path = "eliminar/{idPelicula}")
	public ResponseEntity<String>eliminar(@PathVariable("idPelicula") Integer idPelicula){
		try {
			boolean response = peliculaImp.eliminar(idPelicula);
			if(response == false) {
				return new ResponseEntity<String>("No existe ese "
						+ "registro para eliminar", HttpStatus.OK);
			}
			else 
				return new ResponseEntity<String>("Registro eliminado con exito", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al eliminar pelicula " + 
					e.getMessage(), HttpStatus.OK);
		}
	}
	
	
}
