package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Entities.UsuariosEntity;
import API_SHMS.API_Expo.Models.DTO.EstudiantesDTO;
import API_SHMS.API_Expo.Models.DTO.HorasSocialesDTO;
import API_SHMS.API_Expo.Models.DTO.UsuariosDTO;
import API_SHMS.API_Expo.Services.AuthService;
import API_SHMS.API_Expo.Services.EstudiantesService;
import API_SHMS.API_Expo.Services.HorasSocialesService;
import API_SHMS.API_Expo.Services.UsuariosService;
import API_SHMS.API_Expo.Utils.JWTUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/apiAuth")
public class AuthController {
    @Autowired
    private AuthService service;

    @Autowired
    private JWTUtils jwtUtils;

    @Autowired
    private UsuariosService serviceU;

    @Autowired
    private EstudiantesService serviceE;

    @Autowired
    private HorasSocialesService serviceH;

    @PostMapping("/LoginAdmin")
    private ResponseEntity<?> LogInAdmin(@Valid @RequestBody UsuariosDTO data, HttpServletResponse response){
        //1. Verificar que los datos no esten vacios
        System.out.println("Intentando login para: " + data.getCorreo());
        if (data.getCorreo() == null || data.getCorreo().isBlank() || data.getContrasenia() == null || data.getContrasenia().isBlank()){
            return ResponseEntity.status(401).body(Map.of("result", "Credenciales imcompletas"));
        }
        //2. Enviar los datos al metodo login en service
        if (service.LogInAdmin(data.getCorreo(), data.getContrasenia())){
            UUID ID = service.GetIdAdminEncargado(data.getCorreo());
            addTokenCookie(response, data.getCorreo(), ID);
            return ResponseEntity.ok(Map.of(
                    "result", "Inicio de sesion exitoso"
            ));
        }
        System.out.println("Credenciales incorrectas");
        return ResponseEntity.status(401).body(Map.of("result", "Credenciales incorrectas"));
    }

    @PostMapping("/LoginEncargado")
    private ResponseEntity<?> LogInEncargado(@Valid @RequestBody UsuariosDTO data, HttpServletResponse response){
        //1. Verificar que los datos no esten vacios
        if (data.getCorreo() == null || data.getCorreo().isBlank() || data.getContrasenia() == null || data.getContrasenia().isBlank()){
            return ResponseEntity.status(401).body(Map.of("result", "Credenciales imcompletas"));
        }
        //2. Enviar los datos al metodo login en service
        if (service.LogInEncargado(data.getCorreo(), data.getContrasenia())){
            UUID ID = service.GetIdAdminEncargado(data.getCorreo());
            addTokenCookie(response, data.getCorreo(), ID);
            return ResponseEntity.ok(Map.of(
                    "result", "Inicio de sesion exitoso"
            ));
        }
        return ResponseEntity.status(401).body(Map.of("result", "Credenciales incorrectas"));
    }

    @PostMapping("/LoginEstudiante")
    private ResponseEntity<?> LogInEstudiante(@Valid @RequestBody UsuariosDTO data, HttpServletResponse response){
        //1. Verificar que los datos no esten vacios
        if (data.getCorreo() == null || data.getCorreo().isBlank() || data.getContrasenia() == null || data.getContrasenia().isBlank()){
            return ResponseEntity.status(401).body(Map.of("result", "Credenciales imcompletas"));
        }
        //2. Enviar los datos al metodo login en service
        if (service.LogInEstudiante(data.getCorreo(), data.getContrasenia())){
            Integer Codigo = service.GetCodigoEstudiante(data.getCorreo());
            addTokenCookie(response, data.getCorreo(), Codigo);
            return ResponseEntity.ok(Map.of(
                    "result", "Inicio de sesion exitoso"
            ));
        }
        return ResponseEntity.status(401).body(Map.of("result", "Credenciales incorrectas"));
    }

    /**
     * Se genera el token y se guarda en la Cookie
     * @param response
     * @param
     */
    private void addTokenCookie(HttpServletResponse response, String correo, UUID id) {
        // Obtener el usuario completo de la base de datos
        Optional<UsuariosEntity> userOpt = service.getByUsuario(correo);

        if (userOpt.isPresent()) {
            UsuariosEntity user = userOpt.get();
            String token = jwtUtils.create(
                    String.valueOf(id),
                    user.getCorreo(),
                    user.getRol().getNombreRol() // ← Usar el nombre real del tipo
            );

            String cookieValue = String.format(
                    "authToken=%s; " +
                            "Path=/; " +
                            "HttpOnly; " +
                            "Secure; " +     // ← false para HTTP local
                            "SameSite=None; " +
                            "MaxAge=86400; ",
                    token
            );

            response.addHeader("Set-Cookie", cookieValue);
            response.addHeader("Access-Control-Expose-Headers", "Set-Cookie");
        }
    }

    private void addTokenCookie(HttpServletResponse response, String correo, Integer id) {
        // Obtener el usuario completo de la base de datos
        Optional<UsuariosEntity> userOpt = service.getByUsuario(correo);

        if (userOpt.isPresent()) {
            UsuariosEntity user = userOpt.get();
            String token = jwtUtils.create(
                    String.valueOf(id),
                    user.getCorreo(),
                    user.getRol().getNombreRol() // ← Usar el nombre real del tipo
            );

            String cookieValue = String.format(
                    "authToken=%s; " +
                            "Path=/; " +
                            "HttpOnly; " +
                            "Secure; " +     // ← false para HTTP local
                            "SameSite=None; " +
                            "MaxAge=86400; ",
                    token
            );

            response.addHeader("Set-Cookie", cookieValue);
            response.addHeader("Access-Control-Expose-Headers", "Set-Cookie");
        }
    }

    @GetMapping("/admin")
    public ResponseEntity<?> getCurrentAdminEncargado(Authentication authentication) {
        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of(
                                "authenticated", false,
                                "message", "No autenticado"
                        ));
            }

            // Manejar diferentes tipos de Principal
            String username;
            Collection<? extends GrantedAuthority> authorities;

            if (authentication.getPrincipal() instanceof UserDetails) {
                UserDetails userDetails = (UserDetails) authentication.getPrincipal();
                username = userDetails.getUsername();
                authorities = userDetails.getAuthorities();
            } else {
                username = authentication.getName();
                authorities = authentication.getAuthorities();
            }

            Optional<UsuariosEntity> userOpt = service.getByUsuario(username);

            if (userOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                                "authenticated", false,
                                "message", "Usuario no encontrado"
                        ));
            }

            UsuariosEntity user = userOpt.get();
            UUID ID = service.GetIdAdminEncargado(username);

            return ResponseEntity.ok(Map.of(
                    "authenticated", true,
                    "user", Map.of(
                            "id", ID,
                            "correo", user.getCorreo(),
                            "rol", user.getRol().getNombreRol(),
                            "authorities", authorities.stream()
                                    .map(GrantedAuthority::getAuthority)
                                    .collect(Collectors.toList())
                    )
            ));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "authenticated", false,
                            "message", "Error obteniendo datos de usuario"
                    ));
        }
    }

    @GetMapping("/student")
    public ResponseEntity<?> getCurrentEstudiantes(Authentication authentication) {
        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of(
                                "authenticated", false,
                                "message", "No autenticado"
                        ));
            }

            // Manejar diferentes tipos de Principal
            String username;
            Collection<? extends GrantedAuthority> authorities;

            if (authentication.getPrincipal() instanceof UserDetails) {
                UserDetails userDetails = (UserDetails) authentication.getPrincipal();
                username = userDetails.getUsername();
                authorities = userDetails.getAuthorities();
            } else {
                username = authentication.getName();
                authorities = authentication.getAuthorities();
            }

            Optional<UsuariosEntity> userOpt = service.getByUsuario(username);

            if (userOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                                "authenticated", false,
                                "message", "Usuario no encontrado"
                        ));
            }

            UsuariosEntity user = userOpt.get();
            Integer codigo = service.GetCodigoEstudiante(username);

            return ResponseEntity.ok(Map.of(
                    "authenticated", true,
                    "user", Map.of(
                            "id", codigo,
                            "correo", user.getCorreo(),
                            "rol", user.getRol().getNombreRol(),
                            "authorities", authorities.stream()
                                    .map(GrantedAuthority::getAuthority)
                                    .collect(Collectors.toList())
                    )
            ));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "authenticated", false,
                            "message", "Error obteniendo datos de usuario"
                    ));
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request, HttpServletResponse response) {
        // Crear cookie de expiración con SameSite=None
        String cookieValue = "authToken=; Path=/; HttpOnly; Secure; SameSite=None; MaxAge=0;";

        response.addHeader("Set-Cookie", cookieValue);
        //response.addHeader("Access-Control-Allow-Credentials", "true"); <-- ESTO NO DEBEN AGREGARLO
        response.addHeader("Access-Control-Expose-Headers", "Set-Cookie");

        String origin = request.getHeader("Origin");
        if (origin != null &&
                (origin.contains("localhost") || origin.contains("herokuapp.com"))) {
            response.setHeader("Access-Control-Allow-Origin", origin);
        }
        return ResponseEntity.ok()
                .body("Logout exitoso");
    }

    @PostMapping("/RegisterEstudiante")
    public ResponseEntity<?> RegistrarEstudiante(@Valid @RequestBody EstudiantesDTO json){
        try{
            if (serviceU.existeUsuarioPorCorreo(json.getCorreo_electronico())) {
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Registro Fallido",
                        "message", "El correo electrónico ya está registrado"
                ));
            }

            UsuariosDTO jsonU = new UsuariosDTO();
            jsonU.setCorreo(json.getCorreo_electronico());
            jsonU.setContrasenia(json.getContrasenia());
            jsonU.setId_rol(3);
            UsuariosDTO dtoU = serviceU.crearUsuario(jsonU);

            // Validar que el usuario se creó correctamente
            if (dtoU == null || dtoU.getId() == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Registro Fallido",
                        "message", "No se pudo crear el usuario"
                ));
            }

            UUID idUsuario = dtoU.getId();

            json.setUsuario(idUsuario);
            json.setEstado(true);

            EstudiantesDTO respuesta = serviceE.crearEstudiante(json);

            if (respuesta == null || respuesta.getCodigo() == null) {
                serviceU.eliminarUsuario(idUsuario); // Rollback
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Registro Fallido",
                        "message", "No se pudo crear el estudiante"
                ));
            }

            HorasSocialesDTO horasSociales  = serviceH.crearHorasDeAlumno(json.getCodigo());

            if (horasSociales == null) {
                // Rollback completo
                serviceE.eliminarEstudiante(respuesta.getCodigo());
                serviceU.eliminarUsuario(idUsuario);
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "error",
                        "message", "No se pudo crear el registro de horas sociales"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar Registrar un nuevo estudiante",
                    "", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
