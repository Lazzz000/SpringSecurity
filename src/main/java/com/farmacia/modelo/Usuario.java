package com.farmacia.modelo;

import java.util.Date;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
import jakarta.persistence.*;

@Entity  //jpa
@Table(name="tbl_usuario") //jpa
@Data //lombok
public class Usuario {
	//declaramos los atributos....
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer idusuario;
	
	private String nomusuario;
	private String password;
	private String email;
	private Boolean activo;
	@Temporal(TemporalType.DATE)
	private Date fechareg;

	//**********relaciones:mapeo de la relacion muchos a muchos
	@ManyToMany(fetch=FetchType.EAGER) //jpa
	@JoinTable(     //jpa
		
		name="tbl_usuario_rol",
	    joinColumns=@JoinColumn(name="idusuario"), //jpa
	    inverseJoinColumns=@JoinColumn(name="idrol") //jpa
	)
	private Set<Rol> roles;
} //fin de la clase....
