package ca.ulaval.glo4003.sulvlo.app.integration.station;

import ca.ulaval.glo4003.sulvlo.station.api.request.MarkStationRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import jakarta.ws.rs.core.HttpHeaders;

import static ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT.IT_TEST_PORT;
import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.ACCOUNT_ID_HEADER;

public class StationMaintenanceRequestHelper {

    public static io.restassured.response.Response markRepair(String stationName,
                                                              String userId, String token)
            throws JsonProcessingException {
        MarkStationRequest markStationRequest = new MarkStationRequest();
        markStationRequest.setStationName(stationName);
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .header(ACCOUNT_ID_HEADER, userId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .port(IT_TEST_PORT)
                .body(new ObjectMapper().writeValueAsString(markStationRequest))
                .urlEncodingEnabled(false).post("/api/station/mark:repair");
    }

    public static io.restassured.response.Response markOk(String stationName,
                                                          String userId, String token)
            throws JsonProcessingException {
        MarkStationRequest markStationRequest = new MarkStationRequest();
        markStationRequest.setStationName(stationName);
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .header(ACCOUNT_ID_HEADER, userId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .port(IT_TEST_PORT)
                .body(new ObjectMapper().writeValueAsString(markStationRequest))
                .urlEncodingEnabled(false).post("/api/station/mark:ok");
    }
}
