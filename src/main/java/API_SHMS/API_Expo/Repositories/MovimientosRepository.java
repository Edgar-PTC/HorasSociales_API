package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.MovimientosEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MovimientosRepository extends JpaRepository<MovimientosEntity, UUID> {
    @Override
    Page<MovimientosEntity> findAll(Pageable pageable);

    @Query("SELECT m FROM MovimientosEntity m ORDER BY m.fecha_hora_bitacora DESC")
    Page<MovimientosEntity> findAllDate(Pageable pageable);
}
