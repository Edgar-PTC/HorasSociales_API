package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Entities.AdministradoresEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import API_SHMS.API_Expo.Models.DTO.UsuariosDTO;
import API_SHMS.API_Expo.Services.AuthService;
import API_SHMS.API_Expo.Utils.JWTUtils;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/apiAuth")
public class AuthController {
    @Autowired
    private AuthService service;

    @Autowired
    private JWTUtils jwtUtils;

    @PostMapping("/LoginAdmin")
    private ResponseEntity<String> LogIn(@Valid @RequestBody UsuariosDTO data, HttpServletResponse response){
        //1. Verificar que los datos no esten vacios
        if (data.getCorreo() == null || data.getCorreo().isBlank() || data.getCorreo().isEmpty() || data.getContrasenia() == null || data.getContrasenia().isBlank() || data.getContrasenia().isEmpty()){
            return ResponseEntity.status(401).body("Error: Credenciales imcompletas");
        }
        //2. Enviar los datos al metodo login en service
        if (service.LogInAdmin(data.getCorreo(), data.getContrasenia())){
            return ResponseEntity.ok("Inicio de sesion exitoso");
        }
        return ResponseEntity.status(401).body("Credenciales incorrectas");
    }

    /**
     * Se genera el token y se guarda en la Cookie
     * @param response
     * @param
     */
    private void addTokenCookie(HttpServletResponse response, String correo) {
        // Obtener el usuario completo de la base de datos
        Optional<AdministradoresEntity> userOpt = service.getByAdmin(correo);

        if (userOpt.isPresent()) {
            AdministradoresEntity user = userOpt.get();
            String token = jwtUtils.create(
                    String.valueOf(user.getId()),
                    user.getUsuario().getCorreo(),
                    user.getUsuario().getRol().getNombreRol() // ← Usar el nombre real del tipo
            );

            Cookie cookie = new Cookie("authToken", token);
            cookie.setHttpOnly(true);
            cookie.setSecure(true);
            cookie.setPath("/");
            cookie.setMaxAge(86400);
            response.addCookie(cookie);
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication) {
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

            Optional<AdministradoresEntity> userOpt = service.getByAdmin(username);

            if (userOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                                "authenticated", false,
                                "message", "Usuario no encontrado"
                        ));
            }

            AdministradoresEntity user = userOpt.get();

            return ResponseEntity.ok(Map.of(
                    "authenticated", true,
                    "user", Map.of(
                            "id", user.getId(),
                            "nombre", user.getNombre(),
                            "apellido", user.getApellido(),
                            "correo", user.getUsuario().getCorreo(),
                            "rol", user.getUsuario().getRol().getNombreRol(),
                            "authorities", authorities.stream()
                                    .map(GrantedAuthority::getAuthority)
                                    .collect(Collectors.toList())
                    )
            ));

        } catch (Exception e) {
            //log.error("Error en /me endpoint: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "authenticated", false,
                            "message", "Error obteniendo datos de usuario"
                    ));
        }
    }
}
