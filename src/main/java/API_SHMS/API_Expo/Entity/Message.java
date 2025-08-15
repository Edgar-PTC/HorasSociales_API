package API_SHMS.API_Expo.Entity;

import jakarta.persistence.*;
import lombok.Data;
import org.apache.catalina.User;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tbMensajes")
@Data
public class Message {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "ID_Mensaje", columnDefinition = "RAW(16)")
    private UUID id;

    @Column(name = "Fecha__Hora_Mensaje", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "Mensaje", length = 4000)
    private String content;

    @Column(name = "Imagen_Mensaje", length = 200)
    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "ID_Remitente", referencedColumnName = "ID_Usuario", nullable = false)
    private User sender;

    @ManyToOne
    @JoinColumn(name = "ID_Destinatario", referencedColumnName = "ID_Usuario", nullable = false)
    private User recipient;

    @Column(name = "Estado_Mensaje", nullable = false)
    private Integer status; // 0-unread, 1-read
}