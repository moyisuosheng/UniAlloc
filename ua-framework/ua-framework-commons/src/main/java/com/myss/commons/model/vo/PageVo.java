package com.myss.commons.model.vo;


import com.myss.commons.model.dto.PageDto;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

/**
 * 通用分页结果
 *
 * @param <T>
 */
@Tag(name = "通用的分页结果返回类")
@Data
@NoArgsConstructor
public class PageVo<T extends Collection<?>> {

    /**
     * 页码
     */
    @Schema(defaultValue = "当前页")
    private Long pageNumber;
    /**
     * 页面大小
     */
    @Schema(defaultValue = "每页条数")
    private Long pageSize;
    /**
     * 总条目
     */
    @Schema(defaultValue = "总数")
    private Long total;

    /**
     * 返回数据
     */
    @Schema(defaultValue = "数据")
    private T data;

    /**
     * 页面响应结果
     *
     * @param pageNumber 页码
     * @param pageSize   页面大小
     * @param total      总条目
     */
    public PageVo(Long pageNumber, Long pageSize, Long total) {
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.total = total;
    }

    /**
     * 页面响应结果
     *
     * @param pageNumber 页码
     * @param pageSize   大小
     * @param total      总
     * @param data       数据
     */
    public PageVo(Long pageNumber, Long pageSize, Long total, T data) {
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.total = total;
        this.setData(data);
    }

    /**
     * 页面响应结果
     *
     * @param pageDto 分页参数对象
     * @param data    数据
     */
    public PageVo(PageDto pageDto, T data) {
        if (data == null) {
            throw new NullPointerException();
        }
        this.pageNumber = pageDto.getPageNumber();
        this.pageSize = pageDto.getPageSize();
        this.total = (long) data.size();
        this.setData(data);
    }

    public static <T extends Collection<?>> PageVo<T> ok(T data) {
        return new PageVo<T>(0L, 0L, 0L);
    }

    public static <T extends Collection<?>> PageVo<T> ok() {
        return PageVo.ok(null);
    }
}
