package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.EventosEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface EventosRepository extends JpaRepository<EventosEntity, UUID> {
    Page<EventosEntity> findAll(Pageable pageable);

    @Query("SELECT e FROM EventosEntity e WHERE e.proyecto.id = :idProyecto")
    Page<EventosEntity> findByProyecto(@Param("idProyecto") UUID idProyecto, Pageable pageable);

    @Query("SELECT e FROM EventosEntity e WHERE e.fecha_hora_actividad >= :Fecha ORDER BY e.fecha_hora_actividad ASC")
    Page<EventosEntity> findRecientes(@Param("Fecha")LocalDateTime Fecha, Pageable pageable);

    @Query("SELECT e FROM EventosEntity e WHERE YEAR(e.fecha_hora_actividad) = :year AND MONTH(e.fecha_hora_actividad) = :month")
    List<EventosEntity> findEventosByMonthAndYear(@Param("month") int month, @Param("year") int year);
}
