package ca.ulaval.glo4003.sulvlo.app.integration.user;

import ca.ulaval.glo4003.sulvlo.account.api.request.AccountLoginRequest;
import ca.ulaval.glo4003.sulvlo.account.api.response.AccountLoginResponse;
import ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT;
import ca.ulaval.glo4003.sulvlo.user.api.response.BikeLeaseResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.loginAccount;
import static ca.ulaval.glo4003.sulvlo.app.integration.user.TechBatchMaintenanceRequestHelper.*;

public class TechBatchMaintenanceTestIT extends ServerTestIT {
    private String techIdul;
    private String token;

    @BeforeEach
    void setup() throws JsonProcessingException {
        techIdul = "SEBEY";
        token = loginAccount(new AccountLoginRequest("tech@tech.com",
                "pwd"), techIdul)
                .as(AccountLoginResponse.class).getToken();
    }

    @Test
    void givenBikeLocation_whenRemoveBatch_thenSameSizeHasBikeLocation() throws JsonProcessingException {
        //given
        List<Integer> bikeLocations = List.of(1, 2, 3);
        //when
        int leasedBikes = removeBatchBike(techIdul, token, createMoveBachBikeRequest("Entrée PEPS #3", bikeLocations))
                .as(BikeLeaseResponse[].class).length;
        //then
        Assertions.assertEquals(bikeLocations.size(), leasedBikes);
    }

    @Test
    void givenRemoveBatch_whenAddBatch_thenBatchIsAdded() throws JsonProcessingException {
        //given
        Deque<Integer> bikeLocations = new LinkedList<>();
        bikeLocations.add(1);
        bikeLocations.add(3);
        List<String> leasedBikes = Arrays.stream(removeBatchBike(techIdul, token, createMoveBachBikeRequest("Entrée PEPS #3", (List<Integer>) bikeLocations))
                .as(BikeLeaseResponse[].class)).map(BikeLeaseResponse::getBikeSerialNumber).toList();
        //when
        //then
        addBatchBike(techIdul, token, createReturnBatchBikeRequest("Entrée PEPS #3", leasedBikes.stream()
                .collect(Collectors.toMap(bikeSerialNumber -> bikeSerialNumber, val -> bikeLocations.pop())))).then().statusCode(204);
    }
}
