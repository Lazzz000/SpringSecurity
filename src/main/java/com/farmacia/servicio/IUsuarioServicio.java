package com.farmacia.servicio;

import java.util.List;

import com.farmacia.modelo.Usuario;

public interface IUsuarioServicio {

	//declaramos los metodos...
	void registrarUsuario(Usuario usuario);
	void eliminarUsuario(int id);
	Usuario buscarUsuario(int id);
	List<Usuario> listadoUsuarios();
	Usuario buscarPorNombreUsuario(String nomusuario);
	
} //fin de la interface...
