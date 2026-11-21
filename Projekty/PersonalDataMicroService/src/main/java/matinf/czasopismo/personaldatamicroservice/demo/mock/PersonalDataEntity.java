package matinf.czasopismo.personaldatamicroservice.demo.mock;

import lombok.*;

import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
@EqualsAndHashCode
public class PersonalDataEntity {

    private UUID uuid;
    private String name;
    private String lastName;
    private List<String> hobbies;

}
