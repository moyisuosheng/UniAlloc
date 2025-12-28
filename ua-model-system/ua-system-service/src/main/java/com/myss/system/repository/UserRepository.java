package com.myss.system.repository;

import com.baomidou.mybatisplus.extension.service.IService;
import com.myss.commons.model.dto.LoginDto;
import com.myss.commons.model.dto.RegisterDto;
import com.myss.commons.model.vo.system.LoginVo;
import com.myss.commons.model.vo.system.UserVo;
import com.myss.system.domain.User;


/**
 * 用户服务
 */
public interface UserRepository extends IService<User> {

    /**
     * 用户登录
     *
     * @param loginDto 登录 DTO
     * @return {@link LoginVo }
     */
    LoginVo login(LoginDto loginDto);

    /**
     * 通过 id 获取 User
     *
     * @param userId 用户 ID
     * @return {@link UserVo }
     */
    UserVo findById(Long userId);

    /**
     * 修改密码
     *
     * @param loginDto 登录 DTO
     * @return {@link String }
     */
    String updateByPassword(LoginDto loginDto);

    /**
     * 注册
     *
     * @param dto DTO
     * @return {@link LoginVo }
     */
    LoginVo register(RegisterDto dto);
}
