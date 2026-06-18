package org.lkp.lkp.common;

/**
 * 统一API响应包装类，用于所有JSON接口返回。
 *
 * @param <T> 响应负载数据类型
 */
public class Result<T> {
    private int code;       // 响应状态码
    private boolean success; // 是否成功
    private boolean ok;     // 操作是否成功（与success同义）
    private String message; // 响应消息
    private T data;         // 响应数据

    /**
     * 创建成功响应（默认消息）。
     *
     * @param data 响应数据
     * @param <T>  数据类型
     * @return 成功响应对象
     */
    public static <T> Result<T> success(T data) {
        return new Result<T>(200, true, "操作成功", data);
    }

    /**
     * 创建成功响应（自定义消息）。
     *
     * @param message 响应消息
     * @param data    响应数据
     * @param <T>     数据类型
     * @return 成功响应对象
     */
    public static <T> Result<T> success(String message, T data) {
        return new Result<T>(200, true, message, data);
    }

    /**
     * 创建失败响应。
     *
     * @param code    错误码
     * @param message 错误消息
     * @param <T>     数据类型
     * @return 失败响应对象
     */
    public static <T> Result<T> fail(int code, String message) {
        return new Result<T>(code, false, message, null);
    }

    public Result() {
    }

    private Result(int code, boolean success, String message, T data) {
        this.code = code;
        this.success = success;
        this.ok = success;
        this.message = message;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
        this.ok = success;
    }

    public boolean isOk() {
        return ok;
    }

    public void setOk(boolean ok) {
        this.ok = ok;
        this.success = ok;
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
