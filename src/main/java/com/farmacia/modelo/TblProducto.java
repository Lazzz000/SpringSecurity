package com.farmacia.modelo;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
@Data //lombok
@Entity //jpa
@Table(name="tbl_producto")  //jpa
@Inheritance(strategy=InheritanceType.JOINED)  //herencia en jpa
public class TblProducto {
//declaramos los atributos...
	@Id //jpa
	@GeneratedValue(strategy=GenerationType.IDENTITY) //JPA
	private int idproducto;
	private String nomprod;
	private double precio;
	private double cantidad;
	private double total;
	private String codbarras;
	private String nrolote;
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(iso=ISO.DATE)
	private Date fechaven;
	
	//SETTER Y GETTER
	//CON LOMBOK
	
} //fin de la clase....
