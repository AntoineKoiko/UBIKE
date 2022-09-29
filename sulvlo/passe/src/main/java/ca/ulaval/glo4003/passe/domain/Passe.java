package ca.ulaval.glo4003.passe.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

import java.time.LocalDate;
import java.util.UUID;

public record Passe(
        UUID id,
        String userId,
        @JsonSerialize(using = ToStringSerializer.class)
        LocalDate validityStart,
        @JsonSerialize(using = ToStringSerializer.class)
        LocalDate validityEnd,
        Boolean instantBilling,
        PasseType type
) {
}
