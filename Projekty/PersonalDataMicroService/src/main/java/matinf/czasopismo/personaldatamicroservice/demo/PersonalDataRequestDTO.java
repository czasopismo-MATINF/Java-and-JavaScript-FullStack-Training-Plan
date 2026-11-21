package matinf.czasopismo.personaldatamicroservice.demo;

import java.util.List;
import java.util.UUID;

public record PersonalDataRequestDTO(

        UUID uuid,
        String name,
        String lastName,
        List<String> hobbies

) {}
