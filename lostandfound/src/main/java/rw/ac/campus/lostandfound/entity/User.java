package rw.ac.campus.lostandfound.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

/**
 * USER — A registered student on the platform.
 *
 * KEY POINT: User is linked ONLY to Village (village_id).
 * Because Village → Cell → Sector → District → Province,
 * we can automatically resolve the full location chain
 * without storing province/district/sector/cell on the user.
 *
 * Relationships:
 * - Many-to-One with Village (many users live in one village)
 * - One-to-One with UserProfile
 * - One-to-Many with Item (one user reports many items)
 * - Many-to-Many with Tag (users subscribe to item tags)
 */
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String role;  // "STUDENT" or "ADMIN"

    /**
     * USER → VILLAGE (Many-to-One)
     * This single FK gives us the full location chain:
     * village → cell → sector → district → province
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "village_id", nullable = false)
    private Village village;

    // One-to-One with UserProfile
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private UserProfile userProfile;

    // One user reports many items
    @OneToMany(mappedBy = "reportedBy", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Item> items;

    // Many-to-Many: user subscribes to item tags
    @ManyToMany
    @JoinTable(
        name = "user_tags",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private List<Tag> subscribedTags;
}
