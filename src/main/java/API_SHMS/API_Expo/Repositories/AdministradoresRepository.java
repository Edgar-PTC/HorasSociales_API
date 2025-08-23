package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.AdministradoresEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AdministradoresRepository extends JpaRepository<AdministradoresEntity, UUID> {
    @Override
    Page<AdministradoresEntity> findAll(Pageable pageable);

    @Query("SELECT a FROM AdministradoresEntity a WHERE a.estado_admin = :estado")
    Page<AdministradoresEntity> findAllActive(@Param("estado") Boolean estado,Pageable pageable);

    @Query("SELECT a FROM AdministradoresEntity a WHERE a.usuario.rol.idRol = :idrol AND a.estado_admin = :estado")
    Page<AdministradoresEntity> findByRol(@Param("idrol") Integer idrol, @Param("estado") Boolean estado, Pageable pageable);

    @Query("SELECT a FROM AdministradoresEntity a WHERE a.proyecto_asignado.id = :idProyecto AND a.estado_admin = :estado")
    Page<AdministradoresEntity> findByProyecto(@Param("idProyecto") UUID idProyecto, @Param("estado") Boolean estado, Pageable pageable);

    @Query("SELECT a FROM AdministradoresEntity a WHERE LOWER(a.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    Page<AdministradoresEntity> findByNombre(@Param("nombre") String nombre, Pageable pagesble);
}