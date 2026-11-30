package matinf.czasopismo.personaldatamicroservice.demo.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface PersonalDataJPARepository extends JpaRepository<PersonalDataJPAEntity, UUID> {

}
