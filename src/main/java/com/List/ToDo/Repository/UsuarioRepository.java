package com.List.ToDo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.List.ToDo.Entity.Usuario;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

    Usuario findByEmail( String email);

}
