package matinf.czasopismo.personaldatamicroservice.demo;

import lombok.RequiredArgsConstructor;
import matinf.czasopismo.personaldatamicroservice.demo.jpa.PersonalDataJPAService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping(path = "/personaldatajpa")
@RequiredArgsConstructor
public class PersonalDataControllerJPA {

    private final PersonalDataJPAService personalDataJPAService;

    @RequestMapping(path = "/test", method = RequestMethod.GET)
    public ResponseEntity<String> getTestResponse() {
        return ResponseEntity.ok("TEST RESPONSE");
    }

    /*
    GET PERSONALDATA
     */
    @RequestMapping(path = "/personaldata/{uuid}", method = RequestMethod.GET)
    public ResponseEntity<PersonalDataDTO> getPersonalData(@PathVariable("uuid") UUID uuid) {

        return ResponseEntity.ok(this.personalDataJPAService.getPersonalData(uuid));

    }

    /*
    POST PERSONALDATA
     */
    @RequestMapping(path = "/personaldata", method = RequestMethod.POST)
    public ResponseEntity<PersonalDataDTO> postNewPersonalData(@RequestBody PersonalDataRequestDTO newPersonalData) {

        PersonalDataDTO personalDataDTO = this.personalDataJPAService.newPersonalData(newPersonalData);
        return ResponseEntity.created(URI.create("/personaldatajpa/personaldata/" + personalDataDTO.uuid().toString())).build();

    }

    /*
    PUT PERSONALDATA
     */
    @RequestMapping(path = "/personaldata/{uuid}", method = RequestMethod.PUT)
    public ResponseEntity<PersonalDataDTO> putPersonalData(@PathVariable("uuid") UUID uuid, @RequestBody PersonalDataRequestDTO personalData) {

        if(!uuid.equals(personalData.uuid())) {
            return ResponseEntity.badRequest().build();
        }

        PersonalDataDTO personalDataDTO = this.personalDataJPAService.updatePersonalData(personalData);
        return ResponseEntity.ok(personalDataDTO);

    }

    /*
    DELETE PERSONALDATA
     */
    @RequestMapping(path = "/personaldata/{uuid}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> deletePersonalData(@PathVariable("uuid") UUID uuid) {

        this.personalDataJPAService.deletePersonalData(uuid);
        return ResponseEntity.noContent().build();

    }

}
