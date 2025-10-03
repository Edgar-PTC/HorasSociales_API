package API_SHMS.API_Expo.Repositories;

import API_SHMS.API_Expo.Entities.CategoriaProyectoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaProyectoRepository extends JpaRepository<CategoriaProyectoEntity, Integer> {
    Page<CategoriaProyectoEntity> findAll(Pageable pageable);
    List<CategoriaProyectoEntity> findAll();
}
