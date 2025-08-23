package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.EspecialidadEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EspecialidadRepository extends JpaRepository<EspecialidadEntity, Integer> {
    Page<EspecialidadEntity> findAll(Pageable pageable);
    List<EspecialidadEntity> findAll();
}
