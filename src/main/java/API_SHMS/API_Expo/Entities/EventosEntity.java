package API_SHMS.API_Expo.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "TBEVENTOS")
@Getter @Setter @ToString
@EqualsAndHashCode
public class EventosEntity {
    //atributos
    @Id
    @Column(name = "ID_EVENTO")
    private UUID id;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "ID_COORDINADOR")
    private UUID id_coordinador;

    @Column(name = "ID_PROYECTO")
    private UUID id_proyecto;

    @Column(name = "FECHA_CREACION")
    private LocalDate fecha_creacion;

    @Column(name = "FECHA_HORA_ACTIVIDAD")
    private LocalDateTime fecha_hora_actividad;

    @Column(name = "LUGAR_ACTIVIDAD")
    private String lugar;

    @Column(name = "ESTADO_PROYECTO")
    private Boolean estado;
}
