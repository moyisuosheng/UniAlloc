package com.myss.system.controller;

import com.myss.commons.model.vo.R;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 测试控制器（方法级权限）
 */
@RestController
@RequestMapping("/api/test")
public class TestController {
    /**
     * 普通用户接口（@PreAuthorize 注解）
     */
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/user")
    public R<String> user() {
        return R.success("普通用户可访问");
    }

    /**
     * 管理员接口（@Secured 注解）
     */
    @Secured("ROLE_ADMIN")
    @GetMapping("/admin")
    public R<String> admin() {
        return R.success("管理员可访问");
    }
}