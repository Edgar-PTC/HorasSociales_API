//package API_SHMS.API_Expo.Repositories;
//
//import API_SHMS.API_Expo.Entities.ChatEntity;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//
//@Repository
//public interface ChatRepository extends JpaRepository<ChatEntity, UUID> {
//
//    @Query("SELECT c FROM Chat c WHERE " +
//            "(c.user1.id = :usuario1Id AND c.user2.id = :usuario2Id) OR " +
//            "(c.user1.id = :usuario2Id AND c.user2.id = :usuario1Id)")
//    Optional<ChatEntity> findChatBetweenUsers(@Param("usuario1Id") UUID usuario1Id,
//                                              @Param("usuario2Id") UUID usuario2Id);
//
//    @Query("SELECT c FROM Chat c WHERE " +
//            "(c.user1.id = :userId OR c.user2.id = :userId) AND " +
//            "c.activo = true")
//    List<ChatEntity> findActiveChatsByUser(@Param("userId") UUID userId);
//
//    @Query("SELECT c FROM Chat c WHERE " +
//            "c.user1.id = :userId OR c.user2.id = :userId")
//    List<ChatEntity> findAllChatsByUser(@Param("userId") UUID userId);
//}