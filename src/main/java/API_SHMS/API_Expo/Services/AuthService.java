package API_SHMS.API_Expo.Services;

import API_SHMS.API_Expo.Config.Argon2Password;
import API_SHMS.API_Expo.Entities.AdministradoresEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import API_SHMS.API_Expo.Exceptions.Administradores.ExceptionAdministradorNoEncontrado;
import API_SHMS.API_Expo.Exceptions.Estudiantes.ExceptionCamposFiltradosIncompletos;
import API_SHMS.API_Expo.Models.DTO.AdministradoresDTO;
import API_SHMS.API_Expo.Repositories.AdministradoresRepository;
import API_SHMS.API_Expo.Repositories.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    private AdministradoresRepository repo;

    public boolean LogInAdmin(String correo, String password){
        //Crear objeto de tipo Argon2
        Argon2Password objHash = new Argon2Password();

        //Invocar un metodo para buscar por correo
        Optional<AdministradoresEntity> list = repo.LogInAdmins(correo, true).stream().findFirst();

        if (list.isPresent()){
            AdministradoresEntity admin = list.get();
            String nombreTipoUsuario = admin.getUsuario().getRol().getNombreRol();
            System.out.println("Usuario encontrado ID: " + admin.getId() +
                    ", email: " + admin.getUsuario().getCorreo() +
                    ", rol: " + nombreTipoUsuario +
                    ", idUsuario: " + admin.getUsuario().getId());
            return objHash.VerifyPassword(admin.getUsuario().getContrasenia(), password);
        }
        return false;
    }

    public Optional<AdministradoresEntity> getByAdmin(String correo){
        //Buscar la informacion completa del Admin en la BD
        Optional<AdministradoresEntity> adminOpt = repo.LogInAdmins(correo, true);
        return (adminOpt != null) ? adminOpt : null;
    }
}
