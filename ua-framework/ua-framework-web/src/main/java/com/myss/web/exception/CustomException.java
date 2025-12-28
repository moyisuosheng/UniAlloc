package com.myss.web.exception;

import com.myss.commons.enums.ResultCode;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * 自定义业务异常
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CustomException extends RuntimeException {

    /**
     * 声明响应枚举（错误信息）
     */
    private ResultCode resultCode;

    public CustomException(ResultCode resultCode) {
        super(resultCode.getDesc());
        this.resultCode = resultCode;
    }
}
