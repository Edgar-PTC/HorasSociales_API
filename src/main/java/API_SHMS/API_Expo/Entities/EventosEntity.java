package API_SHMS.API_Expo.Entities;

import jakarta.persistence.*;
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
    
    @Column(name = "ID_COORDINADOR", columnDefinition = "RAW(16)", nullable = false)
    private UUID id_coordinador;

    @ManyToOne
    @JoinColumn(name = "ID_PROYECTO", columnDefinition = "RAW(16)", nullable = false)
    private ProyectosEntity proyecto;

    @Column(name = "FECHA_CREACION")
    private LocalDate fecha_creacion;

    @Column(name = "FECHA_HORA_ACTIVIDAD")
    private LocalDateTime fecha_hora_actividad;

    @Column(name = "LUGAR_ACTIVIDAD")
    private String lugar;

    @Column(name = "ESTADO_PROYECTO")
    private Boolean estado;

    @Column(name = "HORAS_GANADAS")
    private Integer horas_ganadas;

    @Column(name = "FECHA_HORA_LIMITE")
    private LocalDateTime fecha_hora_limite;
}