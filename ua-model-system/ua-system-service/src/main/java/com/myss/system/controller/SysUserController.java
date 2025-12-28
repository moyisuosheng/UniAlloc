package com.myss.system.controller;

import com.myss.system.repository.SysUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户管理控制器（示例：修改用户后清理缓存）
 */
@RestController
@RequestMapping("/admin/sys/user")
@RequiredArgsConstructor
public class SysUserController {

    private final SysUserRepository sysUserRepository;

    private final UserDetailsService userDetailsService;

//    /**
//     * 修改用户信息（如角色、密码、启用状态）
//     */
//    @PostMapping("/update")
//    public String updateUser(@RequestBody SysUser sysUser) {
//        // 1. 更新数据库
//        sysUserRepository.updateById(sysUser);
//
//        // 2. 清理该用户的Redis缓存（核心）
//        userDetailsService.clearUserCache(sysUser.getUsername());
//
//        return "用户修改成功";
//    }

//    /**
//     * 删除用户
//     */
//    @PostMapping("/delete")
//    public String deleteUser(String username) {
//        SysUser sysUser = sysUserRepository.getOne(
//                new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
//        if (sysUser != null) {
//            sysUserRepository.removeById(sysUser.getId());
//            // 清理缓存
//            userDetailsService.clearUserCache(username);
//        }
//        return "用户删除成功";
//    }
}