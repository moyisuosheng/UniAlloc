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
@TableName(value = "sys_role")
public class SysRole extends LogicalEntity<Long> {
    /**
     * 角色编码（如 role_admin）
     */
    @TableField(value = "role_code")
    @Size(max = 50, message = "角色编码（如 role_admin）最大长度要小于 50")
    @NotBlank(message = "角色编码（如 role_admin）不能为空")
    private String roleCode;

    /**
     * 角色名称
     */
    @TableField(value = "role_name")
    @Size(max = 50, message = "角色名称最大长度要小于 50")
    @NotBlank(message = "角色名称不能为空")
    private String roleName;
}