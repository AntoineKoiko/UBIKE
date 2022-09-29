package ca.ulaval.glo4003.common.domain.util;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class ObjectJSON {

    private ObjectJSON() {

    }

    public static String toString(Object value) {
        try {
            final ByteArrayOutputStream out = new ByteArrayOutputStream();
            final ObjectMapper mapper = new ObjectMapper();

            mapper.writeValue(out, value);
            final byte[] data = out.toByteArray();

            return new String(data);
        } catch (IOException e) {
            System.out.println("Error parsing object to json" + e);
            return new String("{}");
        }
    }
}
