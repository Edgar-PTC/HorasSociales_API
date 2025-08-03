package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.ServicioVigenteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ServicioVigenteRepository extends JpaRepository<ServicioVigenteEntity, UUID> {
}
