package matinf.czasopismo.personaldatamicroservice.demo.mock;

import lombok.RequiredArgsConstructor;
import matinf.czasopismo.personaldatamicroservice.demo.PersonalDataDTO;
import matinf.czasopismo.personaldatamicroservice.demo.PersonalDataRequestDTO;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PersonalDataService {

    private final PersonalDataMockDatabase personalDataMockDatabase;

    public PersonalDataDTO getPersonalData(UUID uuid) {

        PersonalDataEntity personalDataEntity = this.personalDataMockDatabase.findByUUID(uuid);

        return new PersonalDataDTO(
                personalDataEntity.getUuid(),
                personalDataEntity.getName(),
                personalDataEntity.getLastName(),
                personalDataEntity.getHobbies()
        );

    }

    public PersonalDataDTO newPersonalData(PersonalDataRequestDTO personalDataRequestDTO) {

        PersonalDataEntity personalDataEntity = this.personalDataMockDatabase.insert(
          PersonalDataEntity.builder()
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

    public PersonalDataDTO updatePersonalData(PersonalDataRequestDTO personalDataRequestDTO) {

        PersonalDataEntity personalDataEntity = this.personalDataMockDatabase.update(
                PersonalDataEntity.builder()
                        .uuid(personalDataRequestDTO.uuid())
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

    public void deletePersonalData(UUID uuid) {
        this.personalDataMockDatabase.delete(uuid);
    }

}
