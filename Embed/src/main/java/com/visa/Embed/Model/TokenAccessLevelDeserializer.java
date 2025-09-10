package com.visa.Embed.Model;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

//Deserializer
public class TokenAccessLevelDeserializer extends JsonDeserializer<TokenAccessLevel> {
 @Override
 public TokenAccessLevel deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JsonProcessingException {
     String value = p.getValueAsString();
     return value != null ? TokenAccessLevel.fromString(value) : null;
 }
}