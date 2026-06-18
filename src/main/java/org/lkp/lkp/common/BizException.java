package org.lkp.lkp.common;

/**
 * 业务异常类，由GlobalExceptionHandler统一转换为API响应。
 */
public class BizException extends RuntimeException {
    private final int code; // 业务错误码

    /**
     * 构造业务异常。
     *
     * @param code    错误码
     * @param message 错误消息
     */
    public BizException(int code, String message) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
