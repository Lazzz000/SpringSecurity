package com.farmacia.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farmacia.modelo.TblProducto;
import com.farmacia.repositorio.IProductoRepositorio;

@Service
public class ProductoServicioImp implements IProductoServicio {
	//inyeccion de dependencia...
	@Autowired
	private IProductoRepositorio iproductorepositorio;

	@Override
	public void registrarProducto(TblProducto tblproducto) {
		//invocamos el metodo save...
		iproductorepositorio.save(tblproducto);
		
	} //fin del metodo...

	@Override
	public List<TblProducto> listadoProducto() {
		//invocamos al metodo findall...
		return (List<TblProducto>) iproductorepositorio.findAll();
	} //fin del metodo.....

	@Override
	public void eliminarProducto(int id) {
		//invocamos el metodo deleteById....
		iproductorepositorio.deleteById(id);
		
	} //fin del metodo....

	@Override
	public TblProducto buscarProducto(int id) {
		//invocamos el metodo findbyid.....
		
		return iproductorepositorio.findById(id).orElse(null);
	} //fin del metodo....

	
} //fin de la clase...
