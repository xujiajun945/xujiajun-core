package com.xujiajun.core.entity;

import com.xujiajun.core.constant.BaseResponseEnum;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@Setter
@Getter
@ToString
public class ResponseData<T> implements Serializable {

	@Serial
    private static final long serialVersionUID = -9111035083111536006L;

	private Integer code;

	private String message;

	private T data;

	public ResponseData() {
		this(BaseResponseEnum.SUCCESS);
	}

	public ResponseData(Integer code, String message) {
		this(code, message, null);
	}

	public ResponseData(Integer code, String message, T data) {
		this.code = code;
		this.message = message;
		this.data = data;
	}

	public ResponseData(T data) {
		this();
		this.data = data;
	}

	public ResponseData(BaseResponseEnum responseEnum) {
		this.code = responseEnum.getCode();
		this.message = responseEnum.getMessage();
	}

	public ResponseData(BaseResponseEnum responseEnum, T data) {
		this.code = responseEnum.getCode();
		this.message = responseEnum.getMessage();
		this.data = data;
	}

	public static <T> ResponseData<T> success() {
		return new ResponseData<>();
	}

	public static <T> ResponseData<T> success(T data) {
		return new ResponseData<>(data);
	}

	public static <T> ResponseData<T> fail() {
		return new ResponseData<>(BaseResponseEnum.FAIL);
	}

	public static <T> ResponseData<T> result(Integer code, String message) {
		return new ResponseData<>(code, message);
	}

	public static <T> ResponseData<T> result(Integer code, String message, T data) {
		return new ResponseData<>(code, message, data);
	}

	public static <T> ResponseData<T> result(BaseResponseEnum responseEnum) {
		return new ResponseData<>(responseEnum);
	}

	public static <T> ResponseData<T> result(BaseResponseEnum responseEnum, T data) {
		return new ResponseData<>(responseEnum, data);
	}

}
