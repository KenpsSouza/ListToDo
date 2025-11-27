package com.List.ToDo.Service;

import com.List.ToDo.Entity.Usuario;
import com.List.ToDo.Repository.UsuarioRepository;
import com.List.ToDo.dto.UsuarioDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
   private final UsuarioRepository usuarioRepository;

   public UsuarioService(UsuarioRepository usuarioRepository) {
       this.usuarioRepository = usuarioRepository;
   }

    public UsuarioDTO criarUsuario(UsuarioDTO dto) {

        Usuario user = new Usuario(dto);
        usuarioRepository.save(user);
        UsuarioDTO udto = new UsuarioDTO(user);
        return udto;
    }
    public Usuario buscarUsuarioPorId(Long id){
        return usuarioRepository.findById(id).get();
    }

    public Usuario deletarUsuario(Long id) {

        Optional<Usuario> usuarioOptional = usuarioRepository.findById(id);

        if (usuarioOptional.isEmpty()) {
            return null;
        }

        Usuario usuario = usuarioOptional.get();
        usuarioRepository.delete(usuario);

        return usuario;
    }


    public Usuario atualizarUsuario(Long id, Usuario dadosAtualizados) {

        Optional<Usuario> usuarioOptional = usuarioRepository.findById(id);

        if (usuarioOptional.isEmpty()) {
            return null;
        }
        Usuario usuario = usuarioOptional.get();
        usuario.setNome(dadosAtualizados.getNome());
        usuario.setEmail(dadosAtualizados.getEmail());
        usuario.setSenha(dadosAtualizados.getSenha());
        return usuarioRepository.save(usuario);
    }



}
