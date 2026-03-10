package rw.ac.campus.lostandfound.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rw.ac.campus.lostandfound.entity.District;
import java.util.List;
import java.util.Optional;

public interface DistrictRepository extends JpaRepository<District, Long> {
    boolean existsByDistrictName(String districtName);
    Optional<District> findByDistrictName(String districtName);
    List<District> findByProvinceId(Long provinceId);
}
