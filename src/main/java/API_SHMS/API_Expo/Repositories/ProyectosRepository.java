package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.ProyectosEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProyectosRepository extends JpaRepository<ProyectosEntity, UUID> {
    Page<ProyectosEntity> findAll(Pageable pageable);

    @Query("SELECT p FROM ProyectosEntity p WHERE LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    Page<ProyectosEntity> findByNombre(@Param("nombre") String nombre, Pageable pageable);

    @Query("SELECT p FROM ProyectosEntity p WHERE p.area.id = :area")
    Page<ProyectosEntity> findByArea(@Param("area") Integer area, Pageable pageable);

    @Query("SELECT p FROM ProyectosEntity p WHERE p.vigencia = :vigencia")
    List<ProyectosEntity> findAllActives(@Param("vigencia") Boolean vigencia);

    @Modifying
    @Transactional
    @Query("UPDATE ProyectosEntity p SET p.vigencia = :estadoProyecto WHERE p.id = :idProyecto")
    int DeshabilitarProyecto(@Param("idProyecto") UUID idProyecto, @Param("estadoProyecto") Boolean estadoProyecto);
}
