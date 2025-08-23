package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.HorasSocialesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface HorasSocialesRepository extends JpaRepository<HorasSocialesEntity, UUID> {
    @Query("SELECT h FROM HorasSocialesEntity h WHERE h.estudiante.codigo = :codigoE")
    HorasSocialesEntity buscarHorasPorCodigo(@Param("codigoE")Integer codigoE);
}
