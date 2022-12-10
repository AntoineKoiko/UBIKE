package ca.ulaval.glo4003.sulvlo.pass.domain;

import java.util.concurrent.TimeUnit;

public record PassUsageDto(TimeUnit timeUnit, int duration) {
}
