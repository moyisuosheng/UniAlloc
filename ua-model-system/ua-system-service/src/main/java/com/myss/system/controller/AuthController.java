package com.myss.system.controller;

import com.myss.commons.model.vo.LoginVo;
import com.myss.commons.model.vo.R;
import com.myss.system.domain.LoginDto;
import com.myss.system.service.AuthService;
import com.myss.web.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 认证控制器（登录/刷新 Token）
 */
@RestController
@RequestMapping("/public/auth/v1")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;

    private final JwtUtil jwtUtil;

    private final AuthService authService;

    /**
     * 登录接口
     */
    @PostMapping("/login")
    public R<LoginVo> login(@RequestBody LoginDto dto) {
//        // 1. 认证用户名密码
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        dto.username(),
//                        dto.password()
//                )
//        );
//        final Object principal = authentication.getPrincipal();
//        // 2. 生成 JWT Token
//        if (principal instanceof CustomUserDetails userDetails) {
//            String token = jwtUtil.generateToken(userDetails);
//
//            // 3. 返回 Token
//            final LoginVo loginVo = new LoginVo();
//            loginVo.setAccessToken(token);
//            loginVo.setExpire(jwtUtil.extractExpiration(token));
//            return R.success(loginVo);
//        } else {
//            throw new AuthenticationServiceException("用户详情格式格式异常");
//        }



        return authService.login(dto);
    }

}