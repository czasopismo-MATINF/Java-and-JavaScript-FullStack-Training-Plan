package matinf.czasopismo.personaldatamicroservice.demo;

import lombok.RequiredArgsConstructor;
import matinf.czasopismo.personaldatamicroservice.demo.mock.PersonalDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping(path = "/personaldata")
@RequiredArgsConstructor
public class PersonalDataController {

    private final PersonalDataService personalDataService;

    @RequestMapping(path = "/test", method = RequestMethod.GET)
    public ResponseEntity<String> getTestResponse() {
        return ResponseEntity.ok("TEST RESPONSE");
    }

    /*
    GET PERSONALDATA
     */
    @RequestMapping(path = "/personaldata/{uuid}", method = RequestMethod.GET)
    public ResponseEntity<PersonalDataDTO> getPersonalData(@PathVariable("uuid") UUID uuid) {

        /*
        return ResponseEntity.ok(new PersonalDataDTO(
                UUID.randomUUID(),
                "MIKOŁAJ",
                "NICE",
                List.of("BEJSBOL", "HOKEJ")
        ));
         */

        return ResponseEntity.ok(this.personalDataService.getPersonalData(uuid));

    }

    /*
    POST PERSONALDATA
     */
    @RequestMapping(path = "/personaldata", method = RequestMethod.POST)
    public ResponseEntity<PersonalDataDTO> postNewPersonalData(@RequestBody PersonalDataRequestDTO newPersonalData) {

        //return ResponseEntity.created(URI.create("/personaldata/personaldata/" + UUID.randomUUID().toString())).build();

        PersonalDataDTO personalDataDTO = this.personalDataService.newPersonalData(newPersonalData);
        return ResponseEntity.created(URI.create("/personaldata/personaldata/" + personalDataDTO.uuid().toString())).build();

    }

    /*
    PUT PERSONALDATA
     */
    @RequestMapping(path = "/personaldata/{uuid}", method = RequestMethod.PUT)
    public ResponseEntity<PersonalDataDTO> putPersonalData(@PathVariable("uuid") UUID uuid, @RequestBody PersonalDataRequestDTO personalData) {

        //return ResponseEntity.ok(new PersonalDataDTO(UUID.randomUUID(), personalData.name(), personalData.lastName(), personalData.hobbies()));

        if(!uuid.equals(personalData.uuid())) {
            return ResponseEntity.badRequest().build();
        }

        PersonalDataDTO personalDataDTO = this.personalDataService.updatePersonalData(personalData);
        return ResponseEntity.ok(personalDataDTO);

    }

    /*
    DELETE PERSONALDATA
     */
    @RequestMapping(path = "/personaldata/{uuid}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> deletePersonalData(@PathVariable("uuid") UUID uuid) {

        //return ResponseEntity.noContent().build();

        this.personalDataService.deletePersonalData(uuid);
        return ResponseEntity.noContent().build();

    }

}
