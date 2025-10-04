package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.ServicioVigenteEntity;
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
public interface ServicioVigenteRepository extends JpaRepository<ServicioVigenteEntity, UUID> {
    Page<ServicioVigenteEntity> findAll(Pageable pageable);

    @Query("SELECT s FROM ServicioVigenteEntity s WHERE s.estado = :estado AND s.estudiante.codigo = :codigo")
    List<ServicioVigenteEntity> findByEstudiante(@Param("estado") Boolean estado, @Param("codigo") Integer codigo);

    @Query("SELECT s FROM ServicioVigenteEntity s WHERE s.estado = true AND s.proyecto.id = :proyecto")
    Page<ServicioVigenteEntity> findByProyecto(@Param("estado") Boolean estado, @Param("proyecto") UUID proyecto, Pageable pageable);

    @Query("SELECT COUNT(s) FROM ServicioVigenteEntity s WHERE s.proyecto.id = :idProyecto AND s.estado = :estado")
    long contarServiciosProyecto(@Param("idProyecto") UUID idProyecto, @Param("estado") Boolean estado);

    @Modifying
    @Transactional
    @Query("UPDATE ServicioVigenteEntity s SET s.estado = false WHERE s.proyecto.id = :idProyecto")
    int DeshabilitarServicios(@Param("idProyecto") UUID idProyecto);

    @Modifying
    @Transactional
    @Query("UPDATE ServicioVigenteEntity s SET s.estado = false WHERE s.estudiante.codigo = :idEstudiante")
    int DeshabilitarServicios(@Param("idEstudiante") Integer idEstudiante);
}
