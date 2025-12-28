package com.myss.commons.model.dto.page;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * @param <T> 泛型类型，表示列表中的元素类型
 * @author valarchie
 */
@EqualsAndHashCode(callSuper = true)
@Data
public abstract class AbstractPageQuery<T> extends AbstractQuery<T> {

    /**
     * 最大页数
     */
    public static final int MAX_PAGE_NUM = 200;

    /**
     * 最大页面大小
     */
    public static final int MAX_PAGE_SIZE = 1000;

    /**
     * 页码
     */
    @Min(value = 1, message = "页码不可小于 {value}")
    protected Long pageNum = 1L;

    /**
     * 页面条目
     */
    @Max(value = MAX_PAGE_SIZE, message = "页面条目不可超过 {value}")
    @Min(value = 1, message = "页面条目不可小于 {value}")
    protected Long pageSize = 10L;


}
