package com.myss.commons.model.vo;

import lombok.Data;

import java.util.Date;

@Data
public class LoginVo {

    /**
     * 访问令牌
     */
    private String accessToken;

    /**
     * 刷新令牌
     */
    private String refreshToken;

    /**
     * 过期
     */
    private Date expire;

}
