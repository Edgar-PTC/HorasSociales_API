package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.MensajeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.UUID;
import java.util.List;

public interface MensajeRepository extends JpaRepository<MensajeEntity, UUID> {

    List<MensajeEntity> findByChatIdChatOrderByFechaHoraMensajeAsc(UUID idChat);

    @Query("SELECT m FROM MensajeEntity m WHERE m.chat.idChat = :chatId ORDER BY m.fechaHoraMensaje DESC")
    List<MensajeEntity> findUltimosMensajesByChat(@Param("chatId") UUID chatId);

    @Query("SELECT m FROM MensajeEntity m WHERE m.remitente.idUsuario = :usuarioId OR m.destinatario.idUsuario = :usuarioId")
    List<MensajeEntity> findByUsuarioId(@Param("usuarioId") UUID usuarioId);

    List<MensajeEntity> findByEstadoMensaje(Integer estado);
}
