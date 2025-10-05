package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.TableroEntity;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TableroRepository extends JpaRepository<TableroEntity, UUID> {
    @Query("SELECT t FROM TableroEntity t ORDER BY t.fechaHoraPublicacion DESC")
    Page<TableroEntity> findAll(Pageable pageable);

    @Query("SELECT t FROM TableroEntity t WHERE t.Proyecto.id = :idProyecto ORDER BY t.fechaHoraPublicacion DESC")
    Page<TableroEntity> findAllByProyecto(@Param("idProyecto") UUID idProyecto, Pageable pageable);

    @Query("SELECT t FROM TableroEntity t WHERE LOWER(t.Coordinador.nombre) LIKE LOWER(CONCAT('%', :nombrecoordi, '%')) ORDER BY t.fechaHoraPublicacion DESC")
    Page<TableroEntity> findByCoordi(@Param("nombrecoordi") String nombrecoordi, Pageable pageable);
}