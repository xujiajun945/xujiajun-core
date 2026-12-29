package com.xujiajun.core.constant;

import lombok.Getter;

@Getter
public enum BaseResponseEnum {
    SUCCESS(200, "success"),
    FAIL(500, "fail"),
    UNAUTHORIZED(401, "unauthorized"),
    FORBIDDEN(403, "forbidden"),
    NOT_FOUND(404, "not found");

    private final int code;
    private final String message;

    BaseResponseEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }

}
