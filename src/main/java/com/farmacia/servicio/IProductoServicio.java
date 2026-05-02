package com.farmacia.servicio;

import java.util.List;

import com.farmacia.modelo.TblProducto;

public interface IProductoServicio {
	//declaramos los metodos...
	void registrarProducto(TblProducto tblproducto);
	List<TblProducto> listadoProducto();
	void eliminarProducto(int id);
	TblProducto buscarProducto(int id);

} //fin de la interface.....
