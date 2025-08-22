package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.ChatEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChatRepository extends JpaRepository<ChatEntity, UUID> {

    @Query("SELECT c FROM ChatEntity c WHERE (c.usuario1.id = :usuario1 AND c.usuario2.id = :usuario2) OR (c.usuario1.id = :usuario2 AND c.usuario2.id = :usuario1)")
    Optional<ChatEntity> findByUsuarios(@Param("usuario1") UUID usuario1, @Param("usuario2") UUID usuario2);

    @Query("SELECT c FROM ChatEntity c WHERE c.usuario1.id = :usuarioId OR c.usuario2.id = :usuarioId")
    List<ChatEntity> findByUsuarioId(@Param("usuarioId") UUID usuarioId);

    @Query("SELECT c FROM ChatEntity c WHERE c.estadoChat = :estado")
    List<ChatEntity> findByEstado(@Param("estado") Integer estado);
}
