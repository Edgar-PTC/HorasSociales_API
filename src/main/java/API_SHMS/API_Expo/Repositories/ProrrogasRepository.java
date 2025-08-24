package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.ProrrogasEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ProrrogasRepository extends JpaRepository<ProrrogasEntity, UUID> {
    @Override
    Page<ProrrogasEntity> findAll(Pageable pageable);

    @Query("SELECT p FROM ProrrogasEntity p WHERE p.aprobacion = :estado")
    Page<ProrrogasEntity> findAllPendient(@Param("estado") Boolean estado, Pageable pageable);

    @Query("SELECT p FROM ProrrogasEntity p WHERE p.evento.proyecto.id = :idProyecto AND p.aprobacion = :estado")
    Page<ProrrogasEntity> findByProyecto(@Param("estado") Boolean estado, @Param("idProyecto")UUID idProyecto, Pageable pageable);


}
