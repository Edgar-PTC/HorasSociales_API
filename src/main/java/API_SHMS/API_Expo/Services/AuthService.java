package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Config.Argon2Password;
import API_SHMS.API_Expo.Entities.AdministradoresEntity;
import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import API_SHMS.API_Expo.Exceptions.Administradores.ExceptionAdministradorNoEncontrado;
import API_SHMS.API_Expo.Exceptions.Estudiantes.ExceptionCamposFiltradosIncompletos;
import API_SHMS.API_Expo.Models.DTO.AdministradoresDTO;
import API_SHMS.API_Expo.Repositories.AdministradoresRepository;
import API_SHMS.API_Expo.Repositories.EstudiantesRepository;
import API_SHMS.API_Expo.Repositories.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    private AdministradoresRepository repoA;

    @Autowired
    private EstudiantesRepository repoE;

    @Autowired
    private UsuariosRepository repoU;

    public boolean LogInAdmin(String correo, String password){
        //Crear objeto de tipo Argon2
        Argon2Password objHash = new Argon2Password();

        //Invocar un metodo para buscar por correo
        Optional<AdministradoresEntity> list = repoA.LogInAdmins(correo, 1, true).stream().findFirst();

        if (list.isPresent()){
            AdministradoresEntity admin = list.get();
            String nombreTipoUsuario = admin.getUsuario().getRol().getNombreRol();
            System.out.println("Usuario encontrado ID: " + admin.getId() +
                    ", email: " + admin.getUsuario().getCorreo() +
                    ", rol: " + nombreTipoUsuario);
            String HashDB = admin.getUsuario().getContrasenia();
            Boolean verify = objHash.VerifyPassword(HashDB, password);
            return verify;
        }
        return false;
    }

    public boolean LogInCoordi(String correo, String password){
        //Crear objeto de tipo Argon2
        Argon2Password objHash = new Argon2Password();

        //Invocar un metodo para buscar por correo
        Optional<AdministradoresEntity> list = repoA.LogInAdmins(correo, 2, true).stream().findFirst();

        if (list.isPresent()){
            AdministradoresEntity admin = list.get();
            String nombreTipoUsuario = admin.getUsuario().getRol().getNombreRol();
            System.out.println("Usuario encontrado ID: " + admin.getId() +
                    ", email: " + admin.getUsuario().getCorreo() +
                    ", rol: " + nombreTipoUsuario);
            String HashDB = admin.getUsuario().getContrasenia();
            Boolean verify = objHash.VerifyPassword(HashDB, password);
            return verify;
        }
        return false;
    }

    public boolean LogInEstudiante(String correo, String password){
        //Crear objeto de tipo Argon2
        Argon2Password objHash = new Argon2Password();

        //Invocar un metodo para buscar por correo
        Optional<EstudiantesEntity> list = repoE.LogInEstudiantes(correo).stream().findFirst();

        if (list.isPresent()){
            EstudiantesEntity estudiante = list.get();
            String nombreTipoUsuario = estudiante.getUsuario().getRol().getNombreRol();
            System.out.println("Usuario encontrado ID: " + estudiante.getCodigo() +
                    ", email: " + estudiante.getUsuario().getCorreo() +
                    ", rol: " + nombreTipoUsuario);
            String HashDB = estudiante.getUsuario().getContrasenia();
            Boolean verify = objHash.VerifyPassword(HashDB, password);
            return verify;
        }
        return false;
    }

    public UUID GetIdAdminCoordi(String correo){
        AdministradoresEntity list = repoA.getIdCorreo(correo, true);
        return list.getId();
    }

    public Integer GetCodigoEstudiante(String correo){
        Optional<EstudiantesEntity> list = repoE.LogInEstudiantes(correo).stream().findFirst();
        EstudiantesEntity estudiante = list.get();
        return estudiante.getCodigo();
    }

    public Optional<UsuariosEntity> getByUsuario(String correo){
        //Buscar la informacion completa del Admin en la BD
        Optional<UsuariosEntity> usuarioOPT = repoU.BuscarUsuario(correo);
        return (usuarioOPT != null) ? usuarioOPT : null;
    }
}
