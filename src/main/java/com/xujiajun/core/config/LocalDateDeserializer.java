package com.xujiajun.core.config;

import com.xujiajun.core.constant.GlobalConstant;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;

import java.time.LocalDate;

public class LocalDateDeserializer extends ValueDeserializer<LocalDate> {

    @Override
    public LocalDate deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
        return LocalDate.parse(p.getValueAsString(), GlobalConstant.DATE_FORMATTER);
    }
}
