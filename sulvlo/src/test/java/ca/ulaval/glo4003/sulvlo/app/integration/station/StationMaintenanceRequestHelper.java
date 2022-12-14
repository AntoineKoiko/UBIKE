package ca.ulaval.glo4003.sulvlo.app.integration.station;

import ca.ulaval.glo4003.sulvlo.app.SulvloApp;
import ca.ulaval.glo4003.sulvlo.station.infra.StationDtoDao;
import ca.ulaval.glo4003.sulvlo.station.infra.StationInfraDto;
import io.restassured.RestAssured;
import jakarta.ws.rs.core.HttpHeaders;

import static ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT.IT_TEST_PORT;
import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.ACCOUNT_ID_HEADER;

public class StationMaintenanceRequestHelper {

    public static io.restassured.response.Response markRepair(String stationName, SulvloApp sulvloApp,
                                                              String userId, String token) {
        String stationNumber = sulvloApp.getServiceLocator().dependencyFor(StationDtoDao.class)
                .findByStationName(stationName).map(StationInfraDto::stationNumber).orElse("");
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .header(ACCOUNT_ID_HEADER, userId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .port(IT_TEST_PORT)
                .urlEncodingEnabled(false).post(String.format("/api/stations/%s/mark:repair", stationNumber));
    }

    public static io.restassured.response.Response markOk(String stationName, SulvloApp sulvloApp,
                                                          String userId, String token) {
        String stationNumber = sulvloApp.getServiceLocator().dependencyFor(StationDtoDao.class)
                .findByStationName(stationName).map(StationInfraDto::stationNumber).orElse("");
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .header(ACCOUNT_ID_HEADER, userId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .port(IT_TEST_PORT)
                .urlEncodingEnabled(false).post(String.format("/api/stations/%s/mark:ok", stationNumber));
    }
}
