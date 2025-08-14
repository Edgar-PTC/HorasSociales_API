package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.EspecialidadEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EspecialidadRepository extends JpaRepository<EspecialidadEntity, Integer> {
}
