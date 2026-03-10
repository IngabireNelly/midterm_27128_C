package rw.ac.campus.lostandfound.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

/**
 * LEVEL 5 — Village (bottom of the hierarchy)
 * Many Villages belong to one Cell.
 * Users are linked ONLY to Village — the rest of the hierarchy
 * is resolved automatically through the relationships.
 *
 * Village → Cell → Sector → District → Province
 */
@Entity
@Table(name = "villages")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Village {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String villageName;  // e.g. "Village A"

    // Many villages → one cell
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cell_id", nullable = false)
    private Cell cell;

    @JsonIgnore
    @OneToMany(mappedBy = "village", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<User> users;
}
