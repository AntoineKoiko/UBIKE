package ca.ulaval.glo4003.sulvlo.app.integration.user;

import ca.ulaval.glo4003.sulvlo.user.api.request.MoveBachBikeRequest;
import ca.ulaval.glo4003.sulvlo.user.api.request.ReturnBatchBikeRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import jakarta.ws.rs.core.HttpHeaders;

import java.util.List;
import java.util.Map;

import static ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT.IT_TEST_PORT;
import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.ACCOUNT_ID_HEADER;

public class TechBatchMaintenanceRequestHelper {
    public static io.restassured.response.Response removeBatchBike(String accountId, String token, MoveBachBikeRequest moveBachBikeRequest)
            throws JsonProcessingException {
        return RestAssured.given()
                .port(IT_TEST_PORT)
                .header("Content-Type", "application/json")
                .header(ACCOUNT_ID_HEADER, accountId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .body(new ObjectMapper().writeValueAsString(moveBachBikeRequest))
                .urlEncodingEnabled(false)
                .post("/api/bikes/batch:remove");
    }

    public static MoveBachBikeRequest createMoveBachBikeRequest(String stationName, List<Integer> bikeLocationNumbers) {
        MoveBachBikeRequest moveBachBikeRequest = new MoveBachBikeRequest();
        moveBachBikeRequest.setBikeLocationNumbers(bikeLocationNumbers);
        moveBachBikeRequest.setStationName(stationName);
        return moveBachBikeRequest;
    }

    public static io.restassured.response.Response addBatchBike(String accountId, String token, ReturnBatchBikeRequest returnBatchBikeRequest)
            throws JsonProcessingException {
        return RestAssured.given()
                .port(IT_TEST_PORT)
                .header("Content-Type", "application/json")
                .header(ACCOUNT_ID_HEADER, accountId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .body(new ObjectMapper().writeValueAsString(returnBatchBikeRequest))
                .urlEncodingEnabled(false)
                .post("/api/bikes/batch:add");
    }

    public static ReturnBatchBikeRequest createReturnBatchBikeRequest(String stationName, Map<String, Integer> locationNumberByBikeSerialNumbers) {
        ReturnBatchBikeRequest returnBatchBikeRequest = new ReturnBatchBikeRequest();
        returnBatchBikeRequest.setToStationName(stationName);
        returnBatchBikeRequest.setLocationNumberByBikeSerialNumbers(locationNumberByBikeSerialNumbers);
        return returnBatchBikeRequest;
    }
}
