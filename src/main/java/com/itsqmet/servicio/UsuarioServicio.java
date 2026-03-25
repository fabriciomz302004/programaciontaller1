package com.itsqmet.servicio;

import com.itsqmet.entidad.Mesero;
import com.itsqmet.entidad.Usuario;
import com.itsqmet.repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServicio {
    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;


    //mostrar la lista de Usuarios
    public List<Usuario> mostrarUsuarios(){
        return usuarioRepositorio.findAll();
    }

    //buscar producto por codigo
    public Optional<Usuario> buscarUsuarioPorId(Long id){
        return usuarioRepositorio.findById(id);
    }

    //buscar Usuario por nombre
    public List<Usuario> buscarUsuarioPorNombre(String buscarUsuario){
        if(buscarUsuario==null||buscarUsuario.isEmpty()){
            return usuarioRepositorio.findAll();
        }else {
            return usuarioRepositorio.findByNombreContainingIgnoreCase(buscarUsuario);
        }
    }

    //guardar Usuario
    public Usuario guardarUsuario(Usuario usuario){
        String passwordEncriptado= passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passwordEncriptado);
        return usuarioRepositorio.save(usuario);
    }

    //eliminar Usuario
    public void eliminarUsuario(Long id){
        usuarioRepositorio.deleteById(id);
    }
}
