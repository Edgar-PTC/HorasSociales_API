package API_SHMS.API_Expo.Entity;

import jakarta.persistence.*;
import lombok.Data;
import org.apache.catalina.User;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tbConversaciones") // Asumo que crearás esta tabla
@Data
public class Chat {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(columnDefinition = "RAW(16)")
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "usuario1_id", nullable = false)
    private User user1;

    @ManyToOne
    @JoinColumn(name = "usuario2_id", nullable = false)
    private User user2;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion;

    @OneToMany(mappedBy = "chat", cascade = CascadeType.ALL)
    private List<Message> mensajes;

    @Column(nullable = false)
    private Boolean activo = true;
}
