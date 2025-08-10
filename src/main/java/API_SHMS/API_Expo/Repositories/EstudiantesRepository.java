package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.EstudiantesEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EstudiantesRepository extends JpaRepository<EstudiantesEntity, Integer> {
    Page<EstudiantesEntity> findAll(Pageable pageable);
}
