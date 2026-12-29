package com.xujiajun.core.util;

import com.xujiajun.core.config.*;
import com.xujiajun.core.constant.GlobalConstant;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public final class JsonUtils {

    // JsonMapper线程安全
    private static final JsonMapper PARSER;

    static {
        SimpleModule module = new SimpleModule();
        module.addSerializer(LocalDate.class, new LocalDateSerializer());
        module.addDeserializer(LocalDate.class, new LocalDateDeserializer());
        module.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer());
        module.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer());
        module.addSerializer(BigDecimal.class, new BigDecimalSerializer());
        module.addDeserializer(BigDecimal.class, new BigDecimalDeserializer());
        PARSER = JsonMapper.builder()
                .defaultDateFormat(new SimpleDateFormat(GlobalConstant.TIME_PATTERN))
                .defaultTimeZone(TimeZone.getDefault())
                // 反序列化时, 当出现未知属性, 不失败
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .propertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
                .addModule(module)
                .build();
    }

    private JsonUtils() {
        throw new RuntimeException("util class can not be init!");
    }

    public static String toJson(Object o) {
        String json = PARSER.writeValueAsString(o);
        return json;
    }

    public static Object parseObject(String json) {
        return parseObject(json, Object.class);
    }

    public static <T> T parseObject(String json, Class<T> t) {
        if (json == null) {
            return null;
        }
        T Object = PARSER.readValue(json, t);
        return Object;
    }

    public static <T> T convertObject(Object o, Class<T> t) {
        if (o == null) {
            return null;
        }
        return PARSER.convertValue(o, t);
    }

    public static <T> List<T> parseArray(String json, Class<T> tClass) {
        return parseArray(json, ArrayList.class, tClass);
    }

    public static <T> List<T> parseArray(String json, Class<? extends List> listClass, Class<T> tClass) {
        if (json == null) {
            return null;
        }
        JavaType javaType = PARSER.getTypeFactory().constructParametricType(listClass, tClass);
        List<T> list = PARSER.readValue(json, javaType);
        return list;
    }

    public static <k, v> Map<k, v> parseMap(String json, Class<k> k, Class<v> v) {
        return parseMap(json, HashMap.class, k, v);
    }

    public static <k, v> Map<k, v> parseMap(String json, Class<? extends Map> mapClass, Class<k> k, Class<v> v) {
        if (json == null) {
            return null;
        }
        JavaType javaType = PARSER.getTypeFactory().constructParametricType(mapClass, k, v);
        Map<k, v> map = PARSER.readValue(json, javaType);
        return map;
    }

    /**
     * 复杂嵌套json
     * example:
     * String multiJson = "[" +
     *                         "{\"param1\": \"value1\", \"param2\": \"value2\"}, " +
     *                         "{\"param3\": \"value3\", \"param4\": \"value4\"}, " +
     *                         "{\"param5\": \"value5\", \"param6\": \"value6\"}"
     *                  + "]";
     * List<Map<String, String>> result = parse(multiJson, ArrayList.class, HashMap.class);
     *
     */
    public static <T> T parse(String json, Class<T> tClass, Class<?>... classes) {
        if (json == null) {
            return null;
        }
        JavaType javaType = PARSER.getTypeFactory().constructParametricType(tClass, classes);
        T t = PARSER.readValue(json, javaType);
        return t;
    }

    public static Object parse(String json, Type type) {
        if (json == null) {
            return null;
        }
        JavaType javaType = PARSER.getTypeFactory().constructType(type);
        Object value = PARSER.readValue(json, javaType);
        return value;
    }

//    public static <T> GenericResponse<T> parseGenericResponse(String json, Type type) {
//        if (json == null) {
//            return null;
//        }
//        JavaType javaType = PARSER.getTypeFactory().constructType(type);
//        JavaType wrappedType = PARSER.getTypeFactory().constructParametricType(GenericResponse.class, javaType);
//        return PARSER.readValue(json, wrappedType);
//    }

}