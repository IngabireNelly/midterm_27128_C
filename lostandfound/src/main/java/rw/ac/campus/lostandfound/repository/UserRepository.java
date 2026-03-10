package rw.ac.campus.lostandfound.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import rw.ac.campus.lostandfound.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);

    /**
     * Retrieve users by PROVINCE CODE.
     * LOGIC: We traverse the full chain:
     * User → Village → Cell → Sector → District → Province
     * Spring JPA resolves this using nested property paths.
     */
    @Query("SELECT u FROM User u WHERE u.village.cell.sector.district.province.provinceCode = :code")
    List<User> findAllByProvinceCode(@Param("code") String code);

    /**
     * Retrieve users by PROVINCE NAME (case-insensitive).
     */
    @Query("SELECT u FROM User u WHERE LOWER(u.village.cell.sector.district.province.provinceName) = LOWER(:name)")
    List<User> findAllByProvinceName(@Param("name") String name);

    /**
     * Retrieve users by DISTRICT NAME.
     */
    @Query("SELECT u FROM User u WHERE LOWER(u.village.cell.sector.district.districtName) = LOWER(:name)")
    List<User> findAllByDistrictName(@Param("name") String name);

    /**
     * Retrieve users by SECTOR NAME.
     */
    @Query("SELECT u FROM User u WHERE LOWER(u.village.cell.sector.sectorName) = LOWER(:name)")
    List<User> findAllBySectorName(@Param("name") String name);

    /**
     * Paginated users by province code — for pagination + sorting demo.
     */
    @Query("SELECT u FROM User u WHERE u.village.cell.sector.district.province.provinceCode = :code")
    Page<User> findAllByProvinceCodePageable(@Param("code") String code, Pageable pageable);
}
