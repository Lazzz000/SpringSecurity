package com.farmacia.repositorio;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.farmacia.modelo.Usuario;

public interface IUsuarioRepositorio  extends CrudRepository<Usuario,Integer>{
     //consultas a  nivel de jpa.....
	@Query("select u from Usuario u join fetch u.roles r where u.nomusuario=:nomusuario")
	Usuario findByNomusuario(@Param("nomusuario") String nomusuario );
	
} //fin de la interface....
