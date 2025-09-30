package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.AdministradoresEntity;
import API_SHMS.API_Expo.Entities.UsuariosEntity;
import API_SHMS.API_Expo.Models.DTO.AdministradoresDTO;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AdministradoresRepository extends JpaRepository<AdministradoresEntity, UUID> {
    @Override
    Page<AdministradoresEntity> findAll(Pageable pageable);

    @Query("SELECT a FROM AdministradoresEntity a WHERE a.estado_admin = :estado")
    Page<AdministradoresEntity> findAllActive(@Param("estado") Boolean estado,Pageable pageable);

    @Query("SELECT a FROM AdministradoresEntity a WHERE a.usuario.rol.idRol = :idrol AND a.estado_admin = :estado")
    Page<AdministradoresEntity> findByRol(@Param("idrol") Integer idrol, @Param("estado") Boolean estado, Pageable pageable);

    @Query("SELECT a FROM AdministradoresEntity a WHERE a.proyecto_asignado.id = :idProyecto AND a.estado_admin = :estado")
    Page<AdministradoresEntity> findByProyecto(@Param("idProyecto") UUID idProyecto, @Param("estado") Boolean estado, Pageable pageable);

    @Query("SELECT a FROM AdministradoresEntity a WHERE LOWER(a.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    Page<AdministradoresEntity> findByNombre(@Param("nombre") String nombre, Pageable pagesble);

    @Query("SELECT a FROM AdministradoresEntity a WHERE a.usuario.correo = :Correo AND a.usuario.rol.idRol = :Id_Rol AND a.estado_admin = :estado")
    Optional<AdministradoresEntity> LogInAdmins(@Param("Correo") String Correo, @Param("Id_Rol") Integer Id_Rol, @Param("estado") Boolean estado);

    @Query("SELECT a FROM AdministradoresEntity a WHERE a.usuario.correo = :Correo AND a.estado_admin = :estado")
    AdministradoresEntity getIdCorreo(@Param("Correo") String Correo, @Param("estado") Boolean estado);

    @Modifying
    @Transactional
    @Query("UPDATE AdministradoresEntity a SET a.estado_admin = :estado WHERE a.id = :idAdmin")
    int DeshabilitarAdmin(@Param("idAdmin") UUID idAdmin, @Param("estado") Boolean estado);

    @Modifying
    @Transactional
    @Query("UPDATE AdministradoresEntity a SET a.proyecto_asignado.id = :idProyecto WHERE a.id = :idAdmin")
    int ModificarProyecto(@Param("idAdmin") UUID idAdmin, @Param("idProyecto") UUID idProyecto);
}