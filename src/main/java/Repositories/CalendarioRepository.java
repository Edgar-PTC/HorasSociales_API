package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.CalendarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CalendarioRepository extends JpaRepository<CalendarioEntity, UUID> {
}
