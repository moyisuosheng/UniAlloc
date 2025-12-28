package com.myss.commons.model.bo;

import lombok.Data;

import java.util.Set;

/**
 * 存储 accessToken 中的用户信息
 */
@Data
public class AuthInfo {

    /**
     * 用户 id
     */
    private Long uid;
    /**
     * 昵称
     */
    private String nickname;
    /**
     * 公司 id
     */
    private Long companyId;
    /**
     * 公司名称
     */
    private String companyName;

    /**
     * 角色
     */
    private Set<String> roles;

    /**
     * 权限
     */
    private Set<String> permissions;

}
