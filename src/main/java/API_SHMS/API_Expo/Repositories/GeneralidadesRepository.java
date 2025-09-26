package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.GeneralidadesEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GeneralidadesRepository extends JpaRepository<GeneralidadesEntity, Integer> {
    @Modifying
    @Transactional
    @Query("UPDATE GeneralidadesEntity g SET g.valor = :ValorGeneralidad WHERE g.id = :idGeneralidad")
    int ActualizarValor(@Param("idGeneralidad")Integer idGeneralidad, @Param("ValorGeneralidad")String ValorGeneralidad);
}
