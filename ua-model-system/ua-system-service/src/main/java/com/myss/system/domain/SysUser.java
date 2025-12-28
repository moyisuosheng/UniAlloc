package com.myss.system.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.myss.mybatis.plus.model.po.LogicalEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "sys_user")
public class SysUser extends LogicalEntity<Long> {
    /**
     * 用户名
     */
    @TableField(value = "username")
    @Size(max = 50, message = "用户名最大长度要小于 50")
    @NotBlank(message = "用户名不能为空")
    private String username;

    /**
     * 加密密码
     */
    @TableField(value = "`password`")
    @Size(max = 100, message = "加密密码最大长度要小于 100")
    @NotBlank(message = "加密密码不能为空")
    private String password;

    /**
     * 是否启用（1=是，0=否）
     */
    @TableField(value = "enabled")
    private Boolean enabled;
}