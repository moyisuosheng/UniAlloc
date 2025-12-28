package com.myss.commons.model.dto;

import jakarta.validation.constraints.Min;
import lombok.Data;


/**
 * 分页参数
 */
@Data
public class PageDto {

    /**
     * 页码
     */
    @Min(value = 0, message = "页码不能小于0")
    private Long pageNumber;
    /**
     * 页面大小
     */
    @Min(value = 1, message = "单页数据量不能小于1")
    private Long pageSize;
    /**
     * 顺序
     */
    private String order;
    /**
     * 排序方式
     */
    private String sort;
}
