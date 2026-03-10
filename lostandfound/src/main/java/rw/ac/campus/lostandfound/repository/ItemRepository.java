package rw.ac.campus.lostandfound.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import rw.ac.campus.lostandfound.entity.Item;
import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {

    boolean existsByTitleAndReportedById(String title, Long userId);

    Page<Item> findByStatus(String status, Pageable pageable);

    Page<Item> findByIsResolved(boolean isResolved, Pageable pageable);

    @Query("SELECT i FROM Item i WHERE " +
           "LOWER(i.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(i.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Item> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);

    List<Item> findByReportedById(Long userId);
}
