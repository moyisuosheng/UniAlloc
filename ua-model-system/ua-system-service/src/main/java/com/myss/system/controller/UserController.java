package com.myss.system.controller;

import com.myss.commons.enums.ResultCode;
import com.myss.commons.model.dto.LoginDto;
import com.myss.commons.model.dto.RegisterDto;
import com.myss.commons.model.vo.R;
import com.myss.commons.model.vo.system.LoginVo;
import com.myss.commons.model.vo.system.UserVo;
import com.myss.system.repository.UserRepository;
import com.myss.web.exception.CustomException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Objects;

/**
 * 用户信息前端控制器
 */
@Valid
@Tag(name = "用户控制器")
@Slf4j
@RestController
@RequestMapping("/v1/public/user/")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    private final RedisTemplate<String, String> redisTemplate;

    /**
     * 用户注册
     *
     * @param dto DTO
     * @return {@link R }<{@link LoginVo }>
     */
    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public R<LoginVo> register(@Valid @RequestBody RegisterDto dto) {
        return R.ok(userRepository.register(dto));
    }

    /**
     * 用户登录
     *
     * @param dto DTO
     * @return {@link R}<{@link LoginVo}>
     */
    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public R<LoginVo> login(@Valid @RequestBody LoginDto dto) {
        return R.ok(userRepository.login(dto));
    }

    /**
     * 通过 id 获取 User
     *
     * @param userId 用户 ID
     * @return {@link R}<{@link UserVo}>
     */
    @Operation(summary = "通过 id 获取 User")
    @GetMapping("/findById/{userId}")
    public R<UserVo> findById(@Valid @PathVariable Long userId) {
        return R.ok(userRepository.findById(userId));
    }

    /**
     * 发送验证码
     *
     * @param param 参数
     * @return {@link R}<{@link String}>
     */
    @Operation(summary = "发送验证码")
    @GetMapping("/common/smsMsg")
    public R<String> smsMsg(@Valid @RequestBody Map<String, String> param) {

        //String phone = param.get("phone");
        //contentClient.smsMsg(phone);

        return R.ok();
    }

    /**
     * 验证验证码
     *
     * @param param 参数
     * @return {@link R}
     */
    @Operation(summary = "验证验证码")
    @PostMapping("/user/changePwd/verify")
    public R<String> verify(@Valid Map<String, String> param) {

        String phone = param.get("phone");
        String code = param.get("code");
        String verifyCody = redisTemplate.opsForValue()
                .get("code:" + phone);

        if (!Objects.equals(verifyCody, code)) {
            throw new CustomException(ResultCode.VERIFY_ERROR);
        }
        return R.ok("true");
    }

    /**
     * 修改密码
     *
     * @param dto DTO
     * @return {@link R}<{@link String}>
     */
    @Operation(summary = "修改密码")
    @PostMapping("/user/changePwd/{verifyToken}")
    public R<String> updateByPassWord(@Valid @RequestBody LoginDto dto) {

        return R.ok(userRepository.updateByPassword(dto));
    }
}
