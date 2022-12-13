package ca.ulaval.glo4003.sulvlo.pass.api;

import ca.ulaval.glo4003.locator.domain.annotation.Component;

import java.util.List;
import java.util.Map;

@Component(uniqueName = "passAssembler")
public class PassAssembler {
    public List<PassStatusResponse> toResponse(Map<String, Boolean> passesStatusByPassNumber) {
        return passesStatusByPassNumber.entrySet().stream().map(entry -> {
            PassStatusResponse passStatusResponse = new PassStatusResponse();
            passStatusResponse.setPassNumber(entry.getKey());
            passStatusResponse.setValid(entry.getValue());
            return passStatusResponse;
        }).toList();
    }
}
