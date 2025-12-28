package com.myss.system.repository.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.myss.system.domain.SysRole;
import com.myss.system.mapper.SysRoleMapper;
import com.myss.system.repository.SysRoleRepository;
import org.springframework.stereotype.Service;

@Service
public class SysRoleRepositoryImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleRepository {

}
