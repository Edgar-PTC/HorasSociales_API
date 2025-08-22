package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;
import java.util.List;

@Entity
@Table(name = "tbChats")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ChatEntity {

    @Id
    @Column(name = "ID_Chat", columnDefinition = "RAW(16)")
    private UUID idChat;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Usuario_1", referencedColumnName = "ID_Usuario", nullable = false)
    @NotNull(message = "El primer usuario no puede quedar en blanco")
    private UsuariosEntity usuario1;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Usuario_2", referencedColumnName = "ID_Usuario", nullable = false)
    @NotNull(message = "El segundo usuario no puede quedar en blanco")
    private UsuariosEntity usuario2;

    @Column(name = "Estado_Chat", nullable = false)
    @NotNull(message = "El estado del chat no puede quedar en blanco")
    private Integer estadoChat;

    @OneToMany(mappedBy = "chat", cascade = CascadeType.ALL)
    private List<MensajeEntity> mensajes;
}