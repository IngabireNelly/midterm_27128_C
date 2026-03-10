package rw.ac.campus.lostandfound.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rw.ac.campus.lostandfound.entity.Sector;
import java.util.List;

public interface SectorRepository extends JpaRepository<Sector, Long> {
    boolean existsBySectorName(String sectorName);
    List<Sector> findByDistrictId(Long districtId);
}
