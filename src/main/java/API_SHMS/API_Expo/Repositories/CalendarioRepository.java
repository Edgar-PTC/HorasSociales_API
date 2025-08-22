package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.CalendarioEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CalendarioRepository extends JpaRepository<CalendarioEntity, UUID> {
    Page<CalendarioEntity> findAll(Pageable pageable);

    @Query("SELECT c FROM CalendarioEntity c WHERE c.Estudiante.codigo = :codigo")
    Page<CalendarioEntity> findAllByEstudiante(@Param("codigo") Integer codigo, Pageable pageable);
}
