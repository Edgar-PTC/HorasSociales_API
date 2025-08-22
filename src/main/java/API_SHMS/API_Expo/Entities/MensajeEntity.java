package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;
import java.util.Date;

@Entity
@Table(name = "tbMensajes")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MensajeEntity {

    @Id
    @Column(name = "ID_Mensaje", columnDefinition = "RAW(16)")
    private UUID idMensaje;

    @Column(name = "Fecha_Hora_Mensaje", nullable = false)
    @NotNull(message = "La fecha y hora no pueden quedar en blanco")
    private Date fechaHoraMensaje;

    @Column(name = "Mensaje", nullable = false, length = 4000)
    @NotBlank(message = "El mensaje no puede quedar vacío")
    @Size(max = 4000, message = "El mensaje no puede exceder los 4000 caracteres")
    private String mensaje;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Remitente", referencedColumnName = "ID_Usuario", nullable = false)
    @NotNull(message = "El remitente no puede quedar en blanco")
    private UsuariosEntity remitente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Destinatario", referencedColumnName = "ID_Usuario", nullable = false)
    @NotNull(message = "El destinatario no puede quedar en blanco")
    private UsuariosEntity destinatario;

    @Column(name = "Estado_Mensaje", nullable = false)
    @NotNull(message = "El estado del mensaje no puede quedar en blanco")
    private Integer estadoMensaje;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Chat_Mensaje", referencedColumnName = "ID_Chat", nullable = false)
    @NotNull(message = "El chat no puede quedar en blanco")
    private ChatEntity chat;
}
