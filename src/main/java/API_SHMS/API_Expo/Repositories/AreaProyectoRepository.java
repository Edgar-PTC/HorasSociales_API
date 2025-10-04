package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.AreaProyectoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AreaProyectoRepository extends JpaRepository<AreaProyectoEntity, Integer> {
    Page<AreaProyectoEntity> findAll(Pageable pageable);
    List<AreaProyectoEntity> findAll();
}
