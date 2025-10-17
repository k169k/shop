package com.self.max.util;

import java.io.Serializable;

public class RespResult<T> implements Serializable {

    //响应数据结果集
    private T data;

    /**
     * 状态码
     * 200 成功
     * 500 失败
     */
    private Integer code;

    /**
     * 响应信息
     */
    private String message;

    public RespResult() {
    }

    public RespResult(T data, Integer code, String message) {
        this.data = data;
        this.code = code;
        this.message = message;
    }
    public RespResult(RespCode respCode, T data) {
        this.code = respCode.getCode();
        this.message = respCode.getMessage();
        this.data = data;
    }

    public static RespResult success() {
        return new RespResult(RespCode.SUCCESS, null);
    }

    public static RespResult success(Object data) {
        return new RespResult(RespCode.SUCCESS, data);
    }

    public static RespResult error() {
        return new RespResult(RespCode.ERROR, null);
    }

    public static RespResult error(String message) {
        return secByError(RespCode.ERROR.getCode(), message);
    }

    //自定义异常
    public static RespResult secByError(Integer code,String message) {
        RespResult err = new RespResult();
        err.setCode(code);
        err.setMessage(message);
        return err;
    }

    public static RespResult error(RespCode resultCode){
        return new RespResult(resultCode, null);
    }

    /**
     * 获取
     * @return data
     */
    public T getData() {
        return data;
    }

    /**
     * 设置
     * @param data
     */
    public void setData(T data) {
        this.data = data;
    }

    /**
     * 获取
     * @return code
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 设置
     * @param code
     */
    public void setCode(Integer code) {
        this.code = code;
    }

    /**
     * 获取
     * @return message
     */
    public String getMessage() {
        return message;
    }

    /**
     * 设置
     * @param message
     */
    public void setMessage(String message) {
        this.message = message;
    }

}
