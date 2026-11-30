package matinf.czasopismo.personaldatamicroservice.demo.jpa;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import matinf.czasopismo.personaldatamicroservice.demo.PersonalDataDTO;
import matinf.czasopismo.personaldatamicroservice.demo.PersonalDataRequestDTO;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PersonalDataJPAService {

    private final PersonalDataJPARepository personalDataJPARepository;

    @Transactional
    public PersonalDataDTO getPersonalData(UUID uuid) {

        PersonalDataJPAEntity personalDataEntity = this.personalDataJPARepository.findById(uuid).get();

        return new PersonalDataDTO(
                personalDataEntity.getUuid(),
                personalDataEntity.getName(),
                personalDataEntity.getLastName(),
                personalDataEntity.getHobbies()
        );

    }

    @Transactional
    public PersonalDataDTO newPersonalData(PersonalDataRequestDTO personalDataRequestDTO) {

        PersonalDataJPAEntity personalDataEntity = this.personalDataJPARepository.save(
          PersonalDataJPAEntity.builder()
                  .name(personalDataRequestDTO.name())
                  .lastName(personalDataRequestDTO.lastName())
                  .hobbies(personalDataRequestDTO.hobbies()
        ).build());

        return new PersonalDataDTO(
                personalDataEntity.getUuid(),
                personalDataEntity.getName(),
                personalDataEntity.getLastName(),
                personalDataEntity.getHobbies()
        );
    }

    @Transactional
    public PersonalDataDTO updatePersonalData(PersonalDataRequestDTO personalDataRequestDTO) {

        PersonalDataJPAEntity personalDataEntity = this.personalDataJPARepository.findById(personalDataRequestDTO.uuid()).get();

        personalDataEntity.setName(personalDataRequestDTO.name());
        personalDataEntity.setLastName(personalDataRequestDTO.lastName());
        personalDataEntity.setHobbies(personalDataRequestDTO.hobbies());

        personalDataEntity = this.personalDataJPARepository.save(personalDataEntity);

        return new PersonalDataDTO(
                personalDataEntity.getUuid(),
                personalDataEntity.getName(),
                personalDataEntity.getLastName(),
                personalDataEntity.getHobbies()
        );

    }

    @Transactional
    public void deletePersonalData(UUID uuid) {
        this.personalDataJPARepository.deleteById(uuid);
    }

}
