package com.myss.file.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.myss.mybatis.plus.model.po.LogicalEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文件信息
 */
@Data
@TableName(value = "file")
@EqualsAndHashCode(callSuper = true)
public class File extends LogicalEntity<Long> {

    /**
     * 文件名
     */
    @TableField(value = "file_name")
    private String fileName;

    /**
     * 文件地址
     */
    @TableField(value = "file_url")
    private String fileUrl;

    /**
     * 标识符
     */
    @TableField(value = "file_identifier")
    private String fileIdentifier;

    /**
     * 文件类型
     */
    @TableField(value = "file_type")
    private String fileType;

    /**
     * 状态 0:禁用;1:正常
     */
    @TableField(value = "status")
    private Integer status;

}