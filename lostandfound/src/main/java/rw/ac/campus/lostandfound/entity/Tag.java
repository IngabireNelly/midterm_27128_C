package rw.ac.campus.lostandfound.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

/**
 * TAG — Many-to-Many with User and Item.
 * Examples: "Electronics", "ID Card", "Bag", "Keys"
 */
@Entity
@Table(name = "tags")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @JsonIgnore
    @ManyToMany(mappedBy = "subscribedTags")
    private List<User> subscribers;

    @JsonIgnore
    @ManyToMany(mappedBy = "tags")
    private List<Item> items;
}
