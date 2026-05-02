package com.farmacia.servicio;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.farmacia.modelo.Rol;
import com.farmacia.modelo.Usuario;
import com.farmacia.repositorio.IUsuarioRepositorio;

@Service
public class UserDetailsServiceImpl implements UserDetailsService{
	//aplicamos la inyeccion de dependencia...
	@Autowired
	private IUsuarioRepositorio usuarioRepositorio;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// 1. Buscar el usuario en la base de datos por su nombre de usuario
        Usuario usuario = usuarioRepositorio.findByNomusuario(username);

        // 2. Verificar si el usuario existe
        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado con el nombre de usuario: " + username);
        }

        // 3. Convertir los roles del modelo a GrantedAuthority de Spring Security
       // Collection<? extends GrantedAuthority> authorities = mapRolesToAuthorities(usuario.getRoles());
        
        //-----------24/11
        List<GrantedAuthority> authorities = usuario.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getNomrol()))
                .collect(Collectors.toList());

        // 4. Devolver un objeto UserDetails de Spring Security
        // org.springframework.security.core.userdetails.User es la implementación común.
        return new org.springframework.security.core.userdetails.User(
            usuario.getNomusuario(),
            usuario.getPassword(), // La contraseña debe ser la ya codificada (hashed)
            usuario.getActivo(), // Activo/Desactivo (enabled)
            true, // account non expired
            true, // credentials non expired
            true, // account non locked
            authorities
        );

	} //fin del metodo.....
	
	//***** creamos un metodo auxiliar para convertir el set<Rol> en Collection......
	private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Set<Rol> roles){
		//retornamos
		return roles.stream()
				.map(rol->new SimpleGrantedAuthority("ROLE_"+rol.getNomrol().toUpperCase()))
				.collect(Collectors.toList());
		
	} //fin del metodo....

} //fin de la clase...
