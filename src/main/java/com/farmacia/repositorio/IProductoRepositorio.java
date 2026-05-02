package com.farmacia.repositorio;

import org.springframework.data.repository.CrudRepository;

import com.farmacia.modelo.TblProducto;

public interface IProductoRepositorio  extends CrudRepository<TblProducto,Integer> {

	
} //fin de la interface.....
