package com.myss.web.domain.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * 自定义用户详情（适配数据库用户）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CacheUserDetails {

    /**
     * 用户 ID
     */
    private Long id;

    /**
     * uuid
     */
    private String uuid;

    /**
     * 用户名
     */
    private String username;

    /**
     * 角色列表（如：ROLE_ADMIN、ROLE_USER）
     */
    private Set<String> roles;

    /**
     * 是否启用
     */
    private Boolean enabled;

}