package com.farmacia.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.farmacia.modelo.TblProducto;
import com.farmacia.servicio.IProductoServicio;

@Controller
@RequestMapping("/crud")
public class ProductoControlador {

	//aplicamos la inyeccion de dependencia...
	@Autowired
	private IProductoServicio iproductoservicio;
	
	
	//error de roles no configurados en spring security.....
		@GetMapping("/error")
	    public String accessDenied() {
	        return "/error/error"; // Retorna el nombre de tu vista (ej. error403.html)
	    }
		
		
		
		@GetMapping("/logueo")
	    public String logueo() {
	        //return "login";
			return "logueo";
	    }  //fin del metodo....
	
	
	
	
	
	
	
	
	
	
	//*********** metodo  listado de productos....
	@GetMapping("/listadoProductos")
	public String listadoProductos(Model modelo) {
		
		List<TblProducto> listar=iproductoservicio.listadoProducto();
		//enviamos hacia la vista
		modelo.addAttribute("listado",listar);
		//retornamos
		return "/Vistas/listadoproducto";
		
	} //fin del metodo....
	//************ creamos el metodo registrar...
	@GetMapping("/registrarProducto2026")
	public String registrarProducto(Model modelo) {
		//realizamos la respectiva instancia de la clase....
		TblProducto producto=new TblProducto();
		//enviamos hacia la vista....
		modelo.addAttribute("regisproducto",producto);
		//retornamos
		return "/Vistas/FrmCrearProducto";
	} //fin del metodo.....
	
	//********realizamos el mapeo  con postmapping(guardar los datos)
	@PostMapping("/GuardarProducto")
	public String guardarProducto(@ModelAttribute TblProducto tblproducto) {
		
		iproductoservicio.registrarProducto(tblproducto);
		//emitimos mensaje por consola
		System.out.println("dato registrado en la bd correctamente !!!!!!");
		//redireccionamos...
		return "redirect:/crud/listadoProductos";
	} //fin del metodo....
	
	//*************** creamos el metodo editar....
	@GetMapping("/editarproducto2026/{id}")
	public String editar(@PathVariable("id") Integer iproducto,Model modelo) {
		
		TblProducto prod=iproductoservicio.buscarProducto(iproducto);
		//enviamos hacia la vista.....
		modelo.addAttribute("regisproducto",prod);
		//retornamos al frmcrearproducto.....
		return "/Vistas/FrmCrearProducto";	
	} //fin del metodo editar...
	
	//realizamos el metodo eliminar
	@GetMapping("/eliminarproducto/{id}")
	public String eliminar(@PathVariable("id") Integer idproducto,Model modelo) {
		
		//instanciamos la clase...
		//TblProducto prod=new TblProducto();
		//prod.setIdproducto(idproducto);
		//invocamos al metodo.....
		iproductoservicio.eliminarProducto(idproducto);
		//actualizamos el listado
		List<TblProducto> listado=iproductoservicio.listadoProducto();
		//redireccionamos
		return "redirect:/crud/listadoProductos";
		
	} //fin del metodo...
} //fin de la clase.....
