package com.myss.commons.model.vo;


import com.myss.commons.enums.ResultCode;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * 通用的结果返回类
 *
 * @param <T>
 */
@Tag(name = "通用的结果返回类")
@Data
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class R<T> {

    /**
     * 正常返回码 100000
     */
    @Schema(defaultValue = "编码")
    private Integer code;
    /**
     * 错误提示
     */
    @Schema(defaultValue = "信息")
    private String msg;
    /**
     * 返回数据
     */
    @Schema(defaultValue = "数据")
    private T data;

    public R() {
        this.code = ResultCode.SUCCESS.getCode();
    }

    public R(Integer code, T data) {
        this.code = code;
        this.data = data;
    }

    public R(ResultCode resultCode, T data) {
        this.code = resultCode.getCode();

        this.msg = resultCode.getDesc();

        this.data = data;
    }

    public R(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static <T> R<T> ok() {
        return ok(null);
    }

    public static <T> R<T> ok(T data) {
        return new R<>(ResultCode.SUCCESS, data);
    }

    public static <T> R<T> error(int code, String msg) {
        return new R<>(code, msg);
    }

    public static <T> R<T> error(ResultCode resultCode) {
        return new R<>(resultCode.getCode(), resultCode.getDesc());
    }

    public static <T> R<T> error(ResultCode resultCode, String resultMessage) {
        return new R<>(resultCode.getCode(), resultMessage);
    }

    public static <T> R<T> success(T data) {
        return new R<>(200, "操作成功", data);
    }

    public static <T> R<T> error(Integer code, String msg) {
        return new R<>(code, msg, null);
    }

    /**
     * 未认证
     *
     * @return {@link R }<{@link T }>
     */
    public static <T> R<T> unAuth() {
        return new R<>(401, "未认证，请先登录");
    }

    /**
     * 权限不足
     *
     * @return {@link R }<{@link T }>
     */
    public static <T> R<T> forbidden() {
        return error(403, "权限不足，无法访问");
    }

}
