package rw.ac.campus.lostandfound.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rw.ac.campus.lostandfound.entity.Cell;
import java.util.List;

public interface CellRepository extends JpaRepository<Cell, Long> {
    boolean existsByCellName(String cellName);
    List<Cell> findBySectorId(Long sectorId);
}
