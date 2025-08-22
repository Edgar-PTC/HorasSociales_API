//package API_SHMS.API_Expo.Repositories;
//
//import API_SHMS.API_Expo.Entities.MessageEntity;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.UUID;
//
//@Repository
//public interface MessageRepository extends JpaRepository<MessageEntity, UUID> {
//    @Query("SELECT m FROM Message m WHERE " +
//            "(m.sender.id = :senderId AND m.recipient.id = :recipientId) OR " +
//            "(m.sender.id = :recipientId AND m.recipient.id = :senderId) " +
//            "ORDER BY m.timestamp DESC")
//    List<MessageEntity> findConversation(@Param("senderId") UUID senderId,
//                                         @Param("recipientId") UUID recipientId);
//
//    @Query("SELECT m FROM Message m WHERE m.recipient.id = :userId AND m.status = 0")
//    List<MessageEntity> findUnreadMessages(@Param("userId") UUID userId);
//
//    @Query("SELECT COUNT(m) FROM Message m WHERE m.recipient.id = :userId AND m.status = 0")
//    int countUnreadMessages(@Param("userId") UUID userId);
//
//    List<MessageEntity> findBySenderId(UUID senderId);
//    List<MessageEntity> findByRecipientId(UUID recipientId);
//}
