package com.dym.mall;

public class ResponseResult<T> {
    String code;
    String message;

    public ResponseResult(String code, String message) {
        super();
        this.code = code;
        this.message = message;
    }

    public static ResponseResult<String> fail(String code, String msg) {
        return new ResponseResult<String>(code, msg);
    }

}
