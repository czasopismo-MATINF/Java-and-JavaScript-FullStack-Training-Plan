package matinf.czasopismo.personaldatamicroservice.demo;

import lombok.RequiredArgsConstructor;
import matinf.czasopismo.personaldata.api.TestresponseApi;
import matinf.czasopismo.personaldata.model.*;
import matinf.czasopismo.personaldata.model.TestResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TestResponseController implements TestresponseApi {

    @Override
    public ResponseEntity<TestResponse> testresponseGet() {
        TestResponse testResponse = new TestResponse();
        testResponse.message("Działa!");
        return ResponseEntity.ok(testResponse);
    }
}
