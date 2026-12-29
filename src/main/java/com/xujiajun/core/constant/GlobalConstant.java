package com.xujiajun.core.constant;

import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class GlobalConstant {

    public static final String INSTANCE_ID = UUID.randomUUID().toString().replace("-", "");

    public static final String TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";

    public static final String DATE_PATTERN = "yyyy-MM-dd";

    public static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern(TIME_PATTERN);

    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern(DATE_PATTERN);
}
