package com.cennavi.core.common;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 封装返回值类
 */
public class ResultObj<T> {
    public static final int SUCCESS = 200;
    public static final int FAUlT = 500;
    @Schema(description = "错误码", example = "200")
    private int code;
    @Schema(description = "提示信息")
    private String message;
    @Schema(description = "数据")
    private T data;

    public ResultObj() {

    }

    public ResultObj(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
