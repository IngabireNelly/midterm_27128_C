package rw.ac.campus.lostandfound.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * USER PROFILE — One-to-One with User.
 * Extra details separated from core user record.
 * The FK (user_id) lives here on the profile side.
 */
@Entity
@Table(name = "user_profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String campusName;
    private String studentId;
    private String profilePictureUrl;
    private String bio;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
}
