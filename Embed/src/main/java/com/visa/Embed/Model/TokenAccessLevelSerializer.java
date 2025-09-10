package com.visa.Embed.Model;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;

// Serializer
public class TokenAccessLevelSerializer extends JsonSerializer<TokenAccessLevel> {
    @Override
    public void serialize(TokenAccessLevel value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        if (value != null) {
            gen.writeString(value.getUnderlyingValue());
        } else {
            gen.writeNull();
        }
    }
}


