package matinf.czasopismo.personaldatamicroservice.demo;

import java.util.UUID;
import java.util.List;

public record PersonalDataDTO(

    UUID uuid,
    String name,
    String lastName,
    List<String> hobbies

) {}
