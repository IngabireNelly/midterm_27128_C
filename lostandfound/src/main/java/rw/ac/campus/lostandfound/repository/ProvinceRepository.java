package rw.ac.campus.lostandfound.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rw.ac.campus.lostandfound.entity.Province;
import java.util.Optional;

public interface ProvinceRepository extends JpaRepository<Province, Long> {
    boolean existsByProvinceCode(String provinceCode);
    boolean existsByProvinceName(String provinceName);
    Optional<Province> findByProvinceCode(String provinceCode);
    Optional<Province> findByProvinceName(String provinceName);
}
