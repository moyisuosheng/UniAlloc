package com.myss.commons.model.dto.page;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;

/**
 * 如果是简单的排序 和 时间范围筛选 可以使用内置的这几个字段
 */
@Data
public abstract class AbstractQuery<T> {

    /**
     * 正序
     */
    private static final String ASC = "asc";
    /**
     * 倒序
     */
    private static final String DESC = "desc";

    /**
     * 排序列
     */
    protected String orderColumn;

    /**
     * 排序方向
     */
    protected String orderDirection;

    /**
     * “时间范围”列
     */
    protected String timeRangeColumn;

    /**
     * 开始时间
     */
    @JsonFormat(shape = Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime beginTime;

    /**
     * 结束时间
     */
    @JsonFormat(shape = Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /**
     * 获取前端传来的排序方向  转换成MyBatisPlus所需的排序参数 boolean=isAsc
     *
     * @return 排序顺序， null为无排序
     */
    public Boolean convertSortDirection() {
        Boolean isAsc = null;
        if (StringUtils.isEmpty(this.orderDirection)) {
            return isAsc;
        }

        if (ASC.equals(this.orderDirection)) {
            isAsc = true;
        }
        if (DESC.equals(this.orderDirection)) {
            isAsc = false;
        }

        return isAsc;
    }

}
