package rw.ac.campus.lostandfound.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rw.ac.campus.lostandfound.entity.Village;
import java.util.List;

public interface VillageRepository extends JpaRepository<Village, Long> {
    boolean existsByVillageName(String villageName);
    List<Village> findByCellId(Long cellId);
}
