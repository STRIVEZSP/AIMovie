package com.jelly.cinema.common.result;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

public class R<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final Integer SUCCESS_CODE = 200;
    private static final Integer DEFAULT_ERROR_CODE = 500;
    private static final String SUCCESS_MESSAGE = "success";
    private static final String DEFAULT_ERROR_MESSAGE = "error";

    private Integer code;

    @JsonProperty("msg")
    private String message;

    private T data;

    public R() {}

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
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

    public static <T> R<T> ok() {
        return restResult(null, SUCCESS_CODE, SUCCESS_MESSAGE);
    }

    public static <T> R<T> ok(T data) {
        return restResult(data, SUCCESS_CODE, SUCCESS_MESSAGE);
    }

    public static <T> R<T> ok(T data, String message) {
        return restResult(data, SUCCESS_CODE, message);
    }

    public static <T> R<T> fail() {
        return restResult(null, DEFAULT_ERROR_CODE, DEFAULT_ERROR_MESSAGE);
    }

    public static <T> R<T> fail(String message) {
        return restResult(null, DEFAULT_ERROR_CODE, message);
    }

    public static <T> R<T> fail(Integer code, String message) {
        return restResult(null, code, message);
    }

    private static <T> R<T> restResult(T data, Integer code, String message) {
        R<T> result = new R<>();
        result.setCode(code);
        result.setData(data);
        result.setMessage(message);
        return result;
    }
}
