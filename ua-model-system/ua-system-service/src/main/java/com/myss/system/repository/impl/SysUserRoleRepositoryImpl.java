package com.myss.system.repository.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.myss.system.domain.SysUserRole;
import com.myss.system.mapper.SysUserRoleMapper;
import com.myss.system.repository.SysUserRoleRepository;
import org.springframework.stereotype.Service;
@Service
public class SysUserRoleRepositoryImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole> implements SysUserRoleRepository{

}
