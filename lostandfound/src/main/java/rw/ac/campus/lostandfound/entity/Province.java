package rw.ac.campus.lostandfound.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

/**
 * LEVEL 1 — Province
 * Top of the Rwanda administrative hierarchy.
 * One Province has many Districts (One-to-Many).
 */
@Entity
@Table(name = "provinces")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Province {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 10)
    private String provinceCode;   // e.g. "KG"

    @Column(nullable = false, unique = true)
    private String provinceName;   // e.g. "Kigali City"

    @JsonIgnore
    @OneToMany(mappedBy = "province", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<District> districts;
}
