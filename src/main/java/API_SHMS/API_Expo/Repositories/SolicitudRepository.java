package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.SolicitudEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface SolicitudRepository extends JpaRepository<SolicitudEntity, UUID> {
    Page<SolicitudEntity> findAll(Pageable pageable);

    @Query("SELECT so FROM SolicitudEntity so WHERE so.aprobacion = true")
    Page<SolicitudEntity> findAllAproved(Pageable pageable);

    @Query("SELECT so FROM SolicitudEntity so WHERE so.aprobacion = false")
    Page<SolicitudEntity> findAllPendient(Pageable pageable);

    @Query("SELECT so FROM SolicitudEntity so WHERE so.aprobacion = false AND so.estudiante.codigo = :estudiante")
    SolicitudEntity findByNombre(@Param("estudiante") Integer codigo);
}
