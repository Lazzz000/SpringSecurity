package com.farmacia.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Saludo {

	//creamos el metodo
	@GetMapping("/saludo")
	public String saludo() {
		//logica....
		//retornamos la vista...
	return "/Vistas/mensaje";
	} //fin del metodo....
	
	
	//ejercicio de refuerzo....
	//crear un metodo de nombre hello
	//y una vista hello...
	//spring boot el secreto es entenderlo desde el inicio !!!!!!!
	
	//crear un medodo de nombre @suma...
	//vista de nombre suma..
	//mostrar la suma de 2 numeros...
	
	@GetMapping("/suma")
	public String suma(Model modelo) {
		//logica....
		int x=10;
		int y=20;
		int resultado=x+y;
		//lo enviamos hacia la vista...
		modelo.addAttribute("resultado",resultado);
		//retornamos la vista...
	return "/Vistas/suma";
	} //fin del metodo....
	
	
} //fin de la clase....
