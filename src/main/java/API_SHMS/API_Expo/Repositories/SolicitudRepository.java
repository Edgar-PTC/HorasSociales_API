package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.SolicitudEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SolicitudRepository extends JpaRepository<SolicitudEntity, UUID> {
}
