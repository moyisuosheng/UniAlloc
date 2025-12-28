package com.myss.system.repository.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.myss.system.domain.SysUser;
import com.myss.system.mapper.SysUserMapper;
import com.myss.system.repository.SysUserRepository;
import org.springframework.stereotype.Service;
@Service
public class SysUserRepositoryImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserRepository{

}
