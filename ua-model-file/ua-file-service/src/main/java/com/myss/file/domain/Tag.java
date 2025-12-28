package com.myss.file.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.myss.mybatis.plus.model.po.LogicalEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 标记
 */
@Data
@TableName(value = "tag")
@EqualsAndHashCode(callSuper = true)
public class Tag extends LogicalEntity<Long> {

    /**
     * 标签名称
     */
    @TableField(value = "tag_name")
    private String tagName;

    /**
     * 状态 0:禁用;1:正常
     */
    @TableField(value = "status")
    private Integer status;

}