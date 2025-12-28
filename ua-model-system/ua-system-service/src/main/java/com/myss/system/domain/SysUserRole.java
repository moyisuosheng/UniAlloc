package com.myss.system.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.myss.mybatis.plus.model.po.LogicalEntity;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "sys_user_role")
public class SysUserRole extends LogicalEntity<Long> {
    /**
     * 用户Id
     */
    @TableField(value = "user_id")
    @NotNull(message = "用户Id不能为null")
    private Long userId;

    /**
     * 角色Id
     */
    @TableField(value = "role_id")
    @NotNull(message = "角色Id不能为null")
    private Long roleId;
}