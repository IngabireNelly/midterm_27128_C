package rw.ac.campus.lostandfound.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rw.ac.campus.lostandfound.entity.Tag;
import java.util.Optional;

public interface TagRepository extends JpaRepository<Tag, Long> {
    boolean existsByName(String name);
    Optional<Tag> findByName(String name);
}
