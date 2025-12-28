package com.myss.mybatis.plus.model.po;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 逻辑删除实体
 *
 * @param <I> 主键类型，推荐为 Long
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class LogicalEntity<I> extends Entity<I> {

    @TableLogic(value = "0", delval = "id")
    @TableField(value = "deleted")
    private I deleted;

}
