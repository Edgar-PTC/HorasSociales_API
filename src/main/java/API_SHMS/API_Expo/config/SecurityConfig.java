package API_SHMS.API_Expo.config;

import API_SHMS.API_Expo.Utils.JwtCookieAuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final JwtCookieAuthFilter jwtCookieAuthFilter;
    private final CorsConfigurationSource corsConfigurationSource; // Inyecta CorsConfigurationSource

    public SecurityConfig(JwtCookieAuthFilter jwtCookieAuthFilter, CorsConfigurationSource corsConfigurationSource) {
        this.jwtCookieAuthFilter = jwtCookieAuthFilter;
        this.corsConfigurationSource = corsConfigurationSource;
    }

    // Configuración de seguridad HTTP
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        //Aqui van todos los endPoints públicos que no requieren de un JWT
        http
                .csrf(csrf -> csrf.disable())  // Nuevo estilo lambda
                .cors(cors -> cors.configurationSource(corsConfigurationSource)) // ← Configura CORS aquí
                .authorizeHttpRequests(auth -> auth  // Cambia authorizeRequests por authorizeHttpRequests
                        //ENDPOINTS DE AUTHENTICATION
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll() // ← Permite preflight requests
                        .requestMatchers(HttpMethod.POST,"/apiAuth/LoginAdmin").permitAll()
                        .requestMatchers(HttpMethod.POST,"/apiAuth/LoginEncargado").permitAll()
                        .requestMatchers(HttpMethod.POST,"/apiAuth/LoginEstudiante").permitAll()
                        .requestMatchers(HttpMethod.POST,"/apiAuth/RegisterEstudiante").permitAll()
                        .requestMatchers(HttpMethod.POST, "/apiAuth/logout").authenticated()
                        .requestMatchers("/apiAuth/admin").authenticated()
                        .requestMatchers("/apiAuth/student").authenticated()

                        //ENDPOINTS DE GENERALIDADES
                        .requestMatchers(HttpMethod.GET,"/apiGeneralidades/getLogo").permitAll()
                        .requestMatchers(HttpMethod.GET,"/apiGeneralidades/getLimiteHoras").permitAll()
                        .requestMatchers(HttpMethod.GET,"/apiGeneralidades/getIcono").permitAll()
                        .requestMatchers(HttpMethod.GET,"/apiGeneralidades/getAllGeneralidades").authenticated()
                        .requestMatchers(HttpMethod.PATCH ,"/apiGeneralidades/ActualizarValor").hasAuthority("ROLE_Administrador")

                        //ENDPOINTS DE ADMINISTRADORESCONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiAdministradores/getAllAdministradores").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiAdministradores/getAllActives").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiAdministradores/getEncargado").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiAdministradores/getByNombre/{nombre}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiAdministradores/getByProyecto/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiAdministradores/getById/{id}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.POST ,"/apiAdministradores/postAdmin").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.PUT ,"/apiAdministradores/putAdministrador/{id}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.PATCH ,"/apiAdministradores/DeshabilitarAdmin/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.PATCH ,"/apiAdministradores/HabilitarAdmin/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.PATCH ,"/apiAdministradores/ModificarProyectoAdmin/{id}/{idProyecto}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.DELETE ,"/apiAdministradores/deleteAdmin/{id}").hasAuthority("ROLE_Administrador")

                        //ENDPOINTS DE AREAPROYECTOCONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiAreasProyectos/getAreasProyectos").permitAll()
                        .requestMatchers(HttpMethod.GET ,"/apiAreasProyectos/cargarAreasProyectos").permitAll()
                        .requestMatchers(HttpMethod.GET ,"/apiAreasProyectos/getbyIDAreasProyectos/{id}").permitAll()
                        .requestMatchers(HttpMethod.POST ,"/apiAreasProyectos/postAreasProyectos").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.PUT ,"/apiAreasProyectos/putAreasProyectos/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.DELETE ,"/apiAreasProyectos/deleteAreasProyectos/{id}").hasAuthority("ROLE_Administrador")

                        //ENDPOINTS DE CALENDARIOCONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiCalendario/getAllCalendario").authenticated()
                        .requestMatchers(HttpMethod.GET ,"/apiCalendario/getById/{id}").authenticated()
                        .requestMatchers(HttpMethod.GET ,"/apiCalendario/getByEstudiante/{codigo}").authenticated()
                        .requestMatchers(HttpMethod.POST ,"/apiCalendario/postCalendario").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.PUT ,"/apiCalendario/putCalendario/{id}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.DELETE ,"/apiCalendario/deleteCalendario/{id}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")

                        //ENDPOINTS DE CLOUDINARYCONTROLLER
                        .requestMatchers(HttpMethod.POST ,"/apiCloudinary/uploadImage").authenticated()
                        .requestMatchers(HttpMethod.POST ,"/apiCloudinary/uploadImageToFolder").authenticated()

                        //ENDPOINTS DE ESPECIALIDADESCONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiEspecialidades/getEspecialidades").permitAll()
                        .requestMatchers(HttpMethod.GET ,"/apiEspecialidades/cargarEspecialidades").permitAll()
                        .requestMatchers(HttpMethod.GET ,"/apiEspecialidades/getbyIDEspecialidades/{id}").permitAll()
                        .requestMatchers(HttpMethod.POST ,"/apiEspecialidades/postEspecialidades").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.PUT ,"/apiEspecialidades/putEspecialidades/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.DELETE ,"/apiEspecialidades/deleteEspecialidades/{id}").hasAuthority("ROLE_Administrador")

                        //ENDPOINTS DE ESTUDIANTESCONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiEstudiantes/getEstudiantes").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiEstudiantes/getIDEstudiantes/{codigo}").authenticated()
                        .requestMatchers(HttpMethod.GET ,"/apiEstudiantes/getByEspecialidadEstudiantes/{especialidad}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.GET ,"/apiEstudiantes/getByNombreEstudiantes/{nombre}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.PUT ,"/apiEstudiantes/putEstudiantes/{codigo}").authenticated()
                        .requestMatchers(HttpMethod.DELETE ,"/apiEstudiantes/deleteEstudiante/{codigo}").hasAuthority("ROLE_Administrador")

                        //ENDPOINTS DE EVENTOSCONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiEventos/getEventos").authenticated()
                        .requestMatchers(HttpMethod.GET ,"/apiEventos/getAllEventosByProyecto/{id}").authenticated()
                        .requestMatchers(HttpMethod.GET ,"/apiEventos/getRecients").authenticated()
                        .requestMatchers(HttpMethod.GET ,"/apiEventos/getbyIdEventos/{id}").authenticated()
                        .requestMatchers(HttpMethod.POST ,"/apiEventos/postEvento").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.PUT ,"/apiEventos/putEventos/{id}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.DELETE ,"/apiEventos/deleteEventos/{id}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")

                        //ENDPOINTS DE HORASSOCIALESCONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiHoras/getByCodigo/{codigo}").authenticated()
                        .requestMatchers(HttpMethod.PUT ,"/apiHoras/putHoras/{id}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.DELETE ,"/apiHoras/deleteHoras/{id}").hasAuthority("ROLE_Administrador")

                        //ENDPOINTS DE MOVIMIENTOSCONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiMovimientos/getAllPage").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiMovimientos/getById/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.POST ,"/apiMovimientos/postMovimiento").hasAuthority("ROLE_Administrador")

                        //ENDPOINTS DE PRORROGASCONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiProrrogas/getAllProrrogas").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiProrrogas/getAllPendientes").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiProrrogas/getByProyecto/{idProyecto}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiProrrogas/getById/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.POST ,"/apiProrrogas/postProrroga").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.PUT ,"/apiProrrogas/putProrroga/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.DELETE ,"/apiProrrogas/deleteProrroga/{id}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")

                        //ENDPOINTS DE PROYECTOSCONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiProyectos/getAllProyectos").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiProyectos/getByNombre/{nombre}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiProyectos/getByArea/{area}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET ,"/apiProyectos/getIDProyectos/{id}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.GET ,"/apiProyectos/cargarProyectos").authenticated()
                        .requestMatchers(HttpMethod.POST ,"/apiProyectos/postProyectos").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.PUT ,"/apiProyectos/putProyectos/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.PATCH ,"/apiProyectos/DesactivarProyecto/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.PATCH ,"/apiProyectos/ActivarProyecto/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.DELETE ,"/apiProyectos/deleteProyectos/{id}").hasAuthority("ROLE_Administrador")

                        //ENDPOINTS DE ROLESCONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiRoles/getAll").permitAll()
                        .requestMatchers(HttpMethod.GET ,"/apiRoles/getById/{id}").permitAll()
                        .requestMatchers(HttpMethod.POST ,"/apiRoles/postRoles").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.PUT ,"/apiRoles/putRoles/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.DELETE ,"/apiRoles/deleteRoles/{id}").hasAuthority("ROLE_Administrador")

                        //ENDPOINTS DE SERVICIOVIGENTECONTROLLER
                        .requestMatchers(HttpMethod.GET ,"/apiServiciosVigentes/getServicios").authenticated()
                        .requestMatchers(HttpMethod.GET ,"/apiServiciosVigentes/getServicioByProyecto/{proyecto}").authenticated()
                        .requestMatchers(HttpMethod.GET ,"/apiServiciosVigentes/getServicioByNombre/{codigo}").authenticated()
                        .requestMatchers(HttpMethod.GET ,"/apiServiciosVigentes/getByIDServicios/{id}").authenticated()
                        .requestMatchers(HttpMethod.GET ,"/apiServiciosVigentes/ContarServicios/{idProyecto}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.POST ,"/apiServiciosVigentes/postServicios").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.PUT ,"/apiServiciosVigentes/putServicios/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.DELETE ,"/apiServiciosVigentes/deleteServicios/{id}").hasAuthority("ROLE_Administrador")

                        //ENDPOINTS DE SOLICITUDCONTROLLER
                        .requestMatchers(HttpMethod.GET , "/apiSolicitudes/getSolicitudes").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET , "/apiSolicitudes/getSolicitudesAproved").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET , "/apiSolicitudes/getSolicitudesPendient").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET , "/apiSolicitudes/getbyIdSolicitudes/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.GET , "/apiSolicitudes/getbyEstudiante/{codigo}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.POST , "/apiSolicitudes/postSolicitud").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.PUT , "/apiSolicitudes/putSolicitud/{id}").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.DELETE , "/apiSolicitudes/deleteSolicitud/{id}").hasAuthority("ROLE_Administrador")

                        //ENDPOINTS DE TABLEROCONTROLLER
                        .requestMatchers(HttpMethod.GET , "/apiTablero/getAllPublicaciones").authenticated()
                        .requestMatchers(HttpMethod.GET , "/apiTablero/getByID/{id}").authenticated()
                        .requestMatchers(HttpMethod.GET , "/apiTablero/getByProyecto/{idProyecto}").authenticated()
                        .requestMatchers(HttpMethod.GET , "/apiTablero/getByCoordi/{nombre}").authenticated()
                        .requestMatchers(HttpMethod.POST , "/apiTablero/postPublicacion").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.PUT , "/apiTablero/putPublicacion/{id}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")
                        .requestMatchers(HttpMethod.DELETE , "/apiTablero/deletePublicacion/{id}").hasAnyAuthority("ROLE_Administrador", "ROLE_Encargado")

                        //ENDPOINTS DE USUARIOSCONTROLLER
                        .requestMatchers(HttpMethod.GET , "/apiUsuarios/getUsuarios").authenticated()
                        .requestMatchers(HttpMethod.GET , "/apiUsuarios/getIdUsuarios/{id}").authenticated()
                        .requestMatchers(HttpMethod.GET , "/apiUsuarios/comprobarUsuario/{correo}").permitAll()
                        .requestMatchers(HttpMethod.POST , "/apiUsuarios/postUsuario").hasAuthority("ROLE_Administrador")
                        .requestMatchers(HttpMethod.PUT , "/apiUsuarios/putUsuarios/{id}").authenticated()
                        .requestMatchers(HttpMethod.DELETE , "/apiUsuarios/deleteEstudiante/{id}").authenticated()

                        .anyRequest().authenticated())
                .sessionManagement(sess -> sess
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtCookieAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
