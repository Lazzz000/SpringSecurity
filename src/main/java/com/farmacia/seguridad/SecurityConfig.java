package com.farmacia.seguridad;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import com.farmacia.servicio.UserDetailsServiceImpl;

@Configuration
@EnableWebSecurity //anotacion que activa la seguridad
public class SecurityConfig {
	//*********** codigo basico en memoria ********

	/*
	 * @Bean public SecurityFilterChain filterchain(HttpSecurity httpsecurity) {
	 * return httpsecurity
	 * 
	 * //1. autorizacion de ruta.... .authorizeHttpRequests(auth->{
	 * 
	 * auth.requestMatchers("/crud/listadoProductos").permitAll();
	 * auth.anyRequest().authenticated();
	 * 
	 * }) //2. formuario de login .formLogin(login->{
	 * 
	 * login.successHandler(sucess()); login.permitAll();
	 * 
	 * }) //3.gestion de sesiones .sessionManagement(session->{
	 * session.sessionCreationPolicy(SessionCreationPolicy.ALWAYS);
	 * session.invalidSessionUrl("/login"); session.maximumSessions(1); //session.ex
	 * }) .build(); } //fin del metodo.... //para redireccionar post login.
	 * 
	 * @Bean public AuthenticationSuccessHandler sucess() {
	 * 
	 * return (request,response,authentication)->{
	 * response.sendRedirect("/crud/registrarProducto2026"); }; } //fin del
	 * metodo...
	 */	
	
	
	//************************** CODIGO CON BD ********
	
	//@Autowired
		//private UserDetailsServiceImpl userdetailserviceimpl;
	
	private final UserDetailsServiceImpl userDetailsService;
	  //  private final BCryptPasswordEncoder passwordEncoder;
	public SecurityConfig(UserDetailsServiceImpl userDetailsService) {
	    this.userDetailsService = userDetailsService;
	}
		
	    @Bean 
		  public  PasswordEncoder passwordEncoder() {
			  return new
		  BCryptPasswordEncoder();
			  } //fin del metodo...
		
				/*
				 * public SecurityConfig(UserDetailsServiceImpl
				 * userDetailsService,BCryptPasswordEncoder passwordEncoder) {
				 * this.userDetailsService = userDetailsService; this.passwordEncoder =
				 * passwordEncoder; }
				 */
		// INYECTAR EL MANEJADOR para el error 403
	    @Autowired
	    private AccessDeniedHandler accessDeniedHandler; // Spring lo inyecta porque tiene @Component
		
		
		  	  
		// 2. Configuración del Authentication Manager (proveedor de autenticación)
		  @Bean
		    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
		        return authenticationConfiguration.getAuthenticationManager();
		    }  //fin del metodo....
		 
			
			/*
			 * @Bean public DaoAuthenticationProvider daoAuthenticationProvider() {
			 * 
			 * DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
			 * 
			 * // 1. Vincula tu servicio para buscar el usuario por nombre
			 * provider.setUserDetailsService(userDetailsService);
			 * 
			 * // 2. Vincula el codificador de contraseñas definido con @Bean // (Llama
			 * almétodo @Bean que creaste arriba)
			 * 
			 * provider.setPasswordEncoder(passwordEncoder());
			 * 
			 * return provider; }
			 */
			   
		   //****************** AuthenticationProvider  .....  16/04*****************
		  //obtiene los detalles del usuario y valida las contraseñas. Específicamente, 
		  //utiliza la inyección basada en el constructor UserDetailsService
		  // (el enfoque moderno y recomendado sobre la inyección por setter) .......
		  
		  
			@Bean
			public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService,PasswordEncoder passwordEncoder) {
				
				DaoAuthenticationProvider authProvider=new DaoAuthenticationProvider(userDetailsService);
				authProvider.setPasswordEncoder(passwordEncoder);
				return authProvider;
				
			} //fin del metodo..
			  

	    // 1. Aquí definimos el usuario (Lo que estaba en tu imagen) --- SIN BASE DE DATOS
		/*
		 * @Bean public UserDetailsService userDetailsService() { UserDetails user =
		 * User.builder() .username("jorge") //username y password autenticacion
		 * .password("{noop}123456") // {noop} es n                                                                                                                                                                                                                                                                                                                                                                                                                                                   ecesario para texto plano
		 * .roles("USER") // Rol por defecto ---- autorizacion.... .build();
		 * 
		 * //busca lista de usuarios a qui mismo en memoria..... //no busca en la
		 * BD...... return new InMemoryUserDetailsManager(user); } //fin del metodo....
		 */
	    // 2. Aquí definimos la seguridad HTTP (Quién puede entrar)
	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        http
	            //Esta sección define las políticas de acceso para las diferentes URLs de tu aplicación.
	            .authorizeHttpRequests((requests) -> requests
	            		//ruta publicas
	            		//es accesible para cualquier persona, incluso si no ha iniciado sesión. No requiere autenticación.
	            	.requestMatchers("/crud/listadoProductos","/crud/error","/crud/logueo").permitAll()	 //no requiere authenticacion
	            	//acceso basado en roles
	            	//.requestMatchers("/user/**").hasAnyRole("ADMIN")  //AGREGADO
	            	// Rutas que requieren roles específicos (Ejemplo)
	               // .requestMatchers("/admin/**").hasRole("ADMIN") // Solo usuarios con ROLE_ADMIN 24/11
	                .requestMatchers(
	                		//Significa que solo los usuarios que poseen el rol ROLE_ADMIN pueden acceder a estas rutas.
	                        "/crud/registrarProducto2026",   //**************reglas en spring security
	                        "/crud/GuardarProducto", 
	                        "/crud/editarproducto2026/**", 
	                        "/crud/eliminarproducto/**"
	                        //Cuando usas .hasRole(), Spring Security automáticamente añade el prefijo ROLE_ al nombre que proporcionas
	                    ).hasRole("ADMIN")  //Por lo tanto, estás buscando el rol completo ROLE_ADMIN en la base de datos (o donde se definan tus roles).
	               // .requestMatchers("/user/**").hasRole("USER")   // Solo usuarios con ROLE_USE   24/11
	                .requestMatchers("/SUPERMAN/**").hasRole("SUPERMAN")
	                
	                //solo puede entrar al sistema los usuarios que tengan roles (admin,user) con el metodo .anyrequest().hasanyrole.....
	                .anyRequest().hasAnyRole("ADMIN","USER")
	                //suficiente con el el logueo para que pueda entrar  al sistema con el metodo(.anyRequest())
	                //.anyRequest().authenticated() // Todo requiere login se refiere a authenticacion.....
	            )  //fin del metodo o seccion....
	            
	         // CONFIGURE EL MANEJADOR DE ACCESO DENEGADO para el error 403
	            .exceptionHandling(
	            		exceptions->exceptions
	            		.accessDeniedHandler(accessDeniedHandler) // Usar el manejador personalizado
	            		
	            		
	            		)  //fin del metodo....
	            
	            //.httpBasic(withDefaults()) // Habilita autenticación básica
	            //.formLogin(withDefaults());
	    		//****************logout personalizado....

	            .logout(logout -> logout
	            	    // 1. La URL donde el formulario debe enviar la petición (por defecto es /logout)
	            	    .logoutUrl("/logout") 
	            	    
	            	    // 2. La URL a la que el usuario será redirigido después del cierre de sesión exitoso.
	            	    // Usamos la URL de login con un parámetro 'logout' para mostrar un mensaje.
	            	    .logoutSuccessUrl("/crud/logueo?logout=true") 
	            	    
	            	    // 3. Permite que cualquiera acceda a la funcionalidad de logout
	            	    .permitAll()
	            	    )
	            .formLogin(form->form
	            		// Opcional: definir la URL del formulario de login
	                  .loginPage("/crud/logueo")                       //personalizado
	                  // .loginProcessingUrl("/autenticar-usuario")   //personalizado		
	            		//redirecciona despues del login a la pagina asignada.
	            		.successHandler(successHandler())    //primera forma de direccionar, permite personalizar....
	                     //ruta del controlador /crud/editar/2 .......
	            		//.defaultSuccessUrl("/crud/editar/2",true)  //segunda forma de direccionar....
	            		//.defaultSuccessUrl("/crud/listadoProductos",true)
	            		//permite que la pagina  de login sea accesible para todos
	            		.permitAll()
	            		); // fin del metodo....     
	           //construimos.......
	        return http.build();
	    }  //fin del metodo principal....
	    
	    //metodo para redireccionar....,permite personalizar....
	    public AuthenticationSuccessHandler successHandler() {
	    	return ((request,response,authentication)->{		
	    		//response.sendRedirect("/crud/registrarProducto2026");
	    		//obtenemos los roles del usuario logueado
	    		var roles=authentication.getAuthorities();
	    		boolean isAdmin=roles.stream()
	    				.anyMatch(r->r.getAuthority().equals("ROLE_ADMIN"));
	    		//aplicamos una condicion
	    		if(isAdmin) {
	    			
	    			//si es BATMAN(ADMIN), va a registrar
	    			response.sendRedirect("/crud/registrarProducto2026");
	    		}else {
	    			//si es un usuario normal, va al listado...
	    			response.sendRedirect("/crud/listadoProductos");
	    			
	    		} //fin de else....
	    	});
	    }  //fin del metodo....

	
} //fin de la clase....
