package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.UsuariosEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface UsuariosRepository extends JpaRepository<UsuariosEntity, UUID> {
    Page<UsuariosEntity> findAll(Pageable pageable);

    @Query("SELECT u FROM UsuariosEntity u WHERE u.correo = :Correo AND u.rol.idRol = 3")
    List<UsuariosEntity> LogInEstudiantes(@Param("Correo") String Correo);

    @Query("SELECT u FROM UsuariosEntity u WHERE u.correo = :Correo AND u.rol.idRol = 2")
    List<UsuariosEntity> LogInCoordinadores(@Param("Correo") String Correo);

    @Query("SELECT u FROM UsuariosEntity u WHERE u.correo = :Correo AND u.contrasenia = :Contra")
    UsuariosEntity BuscarUsuario(@Param("Correo") String Correo, @Param("Contra") String Contra);
}
