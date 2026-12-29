package com.xujiajun.core.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@Setter
@Getter
@ToString
public class BaseQuery implements Serializable {

	@Serial
    private static final long serialVersionUID = -5191954064692479750L;

	private Integer page = 1;

	private Integer rows = 10;

	private Integer position;
}
