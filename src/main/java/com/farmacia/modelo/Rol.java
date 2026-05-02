package com.farmacia.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity   //jpa
@Table(name="tbl_rol") //jpa
@Data //lombok
public class Rol {
//declaramos los atributos
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer idrol;
	private String nomrol;
	private String descripcion;
	
	
	
} //fin de la clas.....
