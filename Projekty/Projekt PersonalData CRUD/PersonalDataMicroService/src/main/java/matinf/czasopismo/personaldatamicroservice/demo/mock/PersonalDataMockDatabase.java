package matinf.czasopismo.personaldatamicroservice.demo.mock;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
@AllArgsConstructor
public class PersonalDataMockDatabase {

    private final Map<UUID, PersonalDataEntity> allData = new ConcurrentHashMap<>();

    /*
    Operacje CRUD
     */

    public PersonalDataEntity findByUUID(UUID uuid) {
        return this.allData.get(uuid);
    }

    public PersonalDataEntity insert(PersonalDataEntity personalDataEntity) {
        UUID uuid = UUID.randomUUID();
        personalDataEntity.setUuid(uuid);
        this.allData.put(uuid, personalDataEntity);
        return this.allData.get(personalDataEntity.getUuid());
    }

    public PersonalDataEntity update(PersonalDataEntity personalDataEntity) {
        this.allData.put(personalDataEntity.getUuid(), personalDataEntity);
        return this.allData.get(personalDataEntity.getUuid());
    }

    public void delete(UUID uuid) {
        this.allData.remove(uuid);
    }

}
