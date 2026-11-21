package matinf.czasopismo.personaldatamicroservice.demo.jpa;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class PersonalDataJPAEntity {

    @Id
    @GeneratedValue
    @ToString.Include
    @EqualsAndHashCode.Include
    @Column(name = "id")
    private UUID uuid;

    @Column(nullable = false, name = "user_name")
    @ToString.Include
    private String name;

    @Column(nullable = false, name = "last_name")
    @ToString.Include
    private String lastName;

    @ElementCollection
    @CollectionTable(
            name = "user_hobbies",
            joinColumns = @JoinColumn(name = "user_id")
    )
    @Column(name = "hobby")
    private List<String> hobbies;

}
