package com.farmacia.repositorio;

import org.springframework.data.repository.CrudRepository;

import com.farmacia.modelo.Rol;

public interface IRolRepositorio  extends CrudRepository<Rol,Integer>{

	//metodo personalizado para buscar un rol por su nombre
	Rol findByNomrol(String nomrol);
	
} //fin de la interface....
