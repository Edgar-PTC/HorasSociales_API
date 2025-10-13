package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EstudiantesRepository extends JpaRepository<EstudiantesEntity, Integer> {
    Page<EstudiantesEntity> findAll(Pageable pageable);

    @Query("SELECT e FROM EstudiantesEntity e " +
            "WHERE e.especialidad.id = :idEspecialidad AND e.estado = :Estado")
    Page<EstudiantesEntity> findByEspecialidad(@Param("idEspecialidad") Integer idEspecialidad, @Param("Estado") Boolean Estado, Pageable pageable);

    @Query("SELECT e FROM EstudiantesEntity e WHERE LOWER(e.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    Page<EstudiantesEntity> findByNombre(@Param("nombre") String nombre, Pageable pageable);

    @Query("SELECT e FROM EstudiantesEntity e WHERE e.usuario.correo = :Correo AND e.usuario.rol.idRol = 3")
    Optional<EstudiantesEntity> LogInEstudiantes(@Param("Correo") String Correo);
}
