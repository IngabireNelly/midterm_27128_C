package rw.ac.campus.lostandfound.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

/**
 * LEVEL 4 — Cell
 * Many Cells belong to one Sector.
 * One Cell has many Villages.
 */
@Entity
@Table(name = "cells")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cell {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String cellName;  // e.g. "Rukiri I"

    // Many cells → one sector
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sector_id", nullable = false)
    private Sector sector;

    @JsonIgnore
    @OneToMany(mappedBy = "cell", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Village> villages;
}
