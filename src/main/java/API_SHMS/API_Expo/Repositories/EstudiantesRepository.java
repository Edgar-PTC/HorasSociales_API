package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EstudiantesRepository extends JpaRepository<EstudiantesEntity, Integer> {
    Page<EstudiantesEntity> findAll(Pageable pageable);

    @Query("SELECT e FROM EstudiantesEntity e " +
            "WHERE e.especialidad.id = :idEspecialidad")
    Page<EstudiantesEntity> findByEspecialidad(@Param("idEspecialidad") Integer idEspecialidad, Pageable pageable);

    @Query("SELECT e FROM EstudiantesEntity e WHERE LOWER(e.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    Page<EstudiantesEntity> findByNombre(@Param("nombre") String nombre, Pageable pageable);
}
