package ca.ulaval.glo4003.config.http;

import java.net.URI;

public record HttpConfigDto(int port, String urlWithPortFormat) {

    public URI createUri() {
        return URI.create(String.format(urlWithPortFormat, port));
    }
}
