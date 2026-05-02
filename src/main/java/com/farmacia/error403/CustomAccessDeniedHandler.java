package com.farmacia.error403;

import java.io.IOException;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response,
			AccessDeniedException accessDeniedException) throws IOException, ServletException {
		
		// Puedes registrar la excepción para propósitos de auditoría
		  System.err.println("Acceso Denegado para el usuario: " +
		  request.getUserPrincipal().getName() + " al recurso: " +
		  request.getRequestURI());
		  
		  // 1. Establecer el código de estado 403 (Forbidden)
		  response.setStatus(HttpServletResponse.SC_FORBIDDEN);
		  
		  // 2. Redirigir a una página de error que tú crearás
		  // Usaremos un parámetro 'error' para mostrar el mensaje en la vista.
		  response.sendRedirect(request.getContextPath() + "/crud/error"); 
		
	}  //fin del metodo....



}  //fin de la clase....
