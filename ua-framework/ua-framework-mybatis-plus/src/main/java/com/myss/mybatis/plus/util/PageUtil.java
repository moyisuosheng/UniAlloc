package com.myss.mybatis.plus.util;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.myss.commons.model.dto.page.AbstractPageQuery;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;

/**
 * 分页 util
 */
public final class PageUtil {

    private PageUtil() {
        throw new IllegalStateException("PageUtil class");
    }

    /**
     * 获取分页对象
     *
     * @param pageQuery 页面查询
     * @return Page<T> 分页对象
     */
    public static <T> Page<T> toPage(AbstractPageQuery<T> pageQuery) {
        if (null == pageQuery) {
            return null;
        }
        return new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
    }

    /**
     * 查询包装器
     *
     * @param queryWrapper 查询包装器
     * @param pageQuery    页面查询
     * @return {@link QueryWrapper }<{@link T }> 添加条件后的 QueryWrapper
     */
    public static <T> QueryWrapper<T> toQueryWrapper(QueryWrapper<T> queryWrapper, AbstractPageQuery<T> pageQuery) {
        if (null == queryWrapper) {
            return PageUtil.toQueryWrapper(pageQuery);
        }

        addSortCondition(queryWrapper, pageQuery);
        addTimeCondition(queryWrapper, pageQuery);
        return queryWrapper;
    }

    /**
     * 查询包装器
     *
     * @param pageQuery 页面查询
     * @return {@link QueryWrapper }<{@link T }> 添加条件后的 QueryWrapper
     */
    public static <T> QueryWrapper<T> toQueryWrapper(AbstractPageQuery<T> pageQuery) {
        final QueryWrapper<T> queryWrapper = new QueryWrapper<>();
        addSortCondition(queryWrapper, pageQuery);
        addTimeCondition(queryWrapper, pageQuery);
        return queryWrapper;
    }

    /**
     * 添加排序条件
     *
     * @param queryWrapper 查询包装器
     * @param pageQuery    页面查询
     */
    public static <T> void addSortCondition(final QueryWrapper<T> queryWrapper, AbstractPageQuery<T> pageQuery) {
        if (null == queryWrapper || null == pageQuery || StringUtils.isEmpty(pageQuery.getOrderColumn())) {
            return;
        }

        final String orderColumn = pageQuery.getOrderColumn();

        final Boolean sortDirection = pageQuery.convertSortDirection();
        if (sortDirection != null) {
            queryWrapper.orderBy(
                    StringUtils.isNotEmpty(orderColumn), sortDirection,
                    StringUtils.lowerCase(orderColumn)
            );
        }
    }

    /**
     * 加时间条件
     *
     * @param queryWrapper 查询包装器
     * @param pageQuery    页面查询
     */
    public static <T> void addTimeCondition(final QueryWrapper<T> queryWrapper, AbstractPageQuery<T> pageQuery) {
        if (null == queryWrapper || null == pageQuery || StringUtils.isEmpty(pageQuery.getTimeRangeColumn())) {
            return;
        }
        final String timeRangeColumn = pageQuery.getTimeRangeColumn();
        final LocalDateTime beginTime = pageQuery.getBeginTime();
        final LocalDateTime endTime = pageQuery.getEndTime();

        queryWrapper.ge(beginTime != null, StringUtils.lowerCase(timeRangeColumn), beginTime)
                .le(endTime != null, StringUtils.lowerCase(timeRangeColumn), endTime);
    }
}
