package API_SHMS.API_Expo.Models.DTO;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.UUID;

@Getter @Setter @EqualsAndHashCode @ToString
public class EstudiantesDTO {

    //Atributos
   private Integer codigo;

   @NotBlank(message = "El nombre del estudiante no puede quedar vacío")
   @Size(min = 4, max = 30, message = "El nombre no puede tener menos de 4 letras")
   private String nombre;

   @NotBlank(message = "El apellido del estudiante no puede Quedar vacío")
   @Size(min = 4, message = "El apellido no puede tener menos de 4 letras")
   private String apellido;

   @NotBlank(message = "El año academico del estudiante no puede quedar vacío")
   private String año_academico;

   @NotNull
   @Getter @Setter @Positive(message = "El numero debe ser mayor a 0")
   private Integer especialidad;

   @NotBlank(message = "La seccion academica no puede quedar en blanco")
   @Size(min = 2, max = 2)
   private String seccion_academica;

   @NotBlank(message = "No puede faltar la foto de perfil del estudiante")
   private String foto;

   @NotNull(message = "El id del usuario no puede quedar en blanco")
   private UUID usuario;

   @Setter @Getter @NotNull(message = "El estado del Estudiante no puede quedar en blanco")
   private Boolean estado;

   private String nombre_Especialidad;

   private String coordinador;

   private String correo_electronico;

   private String contrasenia;
}
