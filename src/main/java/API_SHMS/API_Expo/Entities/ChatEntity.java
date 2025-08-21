package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import lombok.Data;
import org.apache.catalina.User;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "TBCHATS") // Asumo que crearás esta tabla
@Data
public class ChatEntity {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "ID_CHAT", columnDefinition = "RAW(16)")
    private UUID id;

    @Column(name = "USUARIO_1", nullable = false, columnDefinition = "RAW(16)")
    private UUID user1;

    @Column(name = "USUARIO_2", nullable = false, columnDefinition = "RAW(16)")
    private UUID user2;

    @OneToMany(mappedBy = "chat", cascade = CascadeType.ALL)
    private List<MessageEntity> mensajes;

    @Column(name = "ESTADO_CHAT", nullable = false)
    private Boolean activo;
}
