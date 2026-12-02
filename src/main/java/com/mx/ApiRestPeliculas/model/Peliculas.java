package com.mx.ApiRestPeliculas.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

//Mapear la tabla 
//Estereotipos o anotaciones para acceder a las funcionalidades de las dependencias

@Entity
@Table(name = "PELICULAS")
@Data
public class Peliculas {
	// De preferencia utilizar tipos de datos no primitivos
	
	@Id // Todas las tablas deben tener un identificador unico
	@GeneratedValue(strategy = GenerationType.IDENTITY)   // Esto solo se agrega si el id es autoincrementable
	@Column(name = "ID_PELICULA", columnDefinition = "INT", nullable = false)
	private Integer idPelicula;
	
	@Column(name = "NOMBRE", columnDefinition = "VARCHAR2(100)", nullable = false)
	private String nombre;
	
	@Column(name = "GENERO", columnDefinition = "VARCHAR2(100)", nullable = true)
	private String genero;	
	
	@Column(name = "PRECIO", columnDefinition = "FLOAT", nullable = false)
	private Float precio;
		
	@Column(name = "FECHA_ESTRENO", columnDefinition = "DATE", nullable = false)
	private LocalDate fechaEstreno;
}
