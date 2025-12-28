package com.myss.web.convertor;


import com.myss.web.domain.bo.CacheUserDetails;
import com.myss.web.domain.bo.CustomUserDetails;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * 用户详情转换器
 */
@Mapper(componentModel = "spring")
public interface UserDetailsConvertor {

    CacheUserDetails bo2bo(CustomUserDetails bo);

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "authorities", ignore = true)
    CustomUserDetails bo2bo(CacheUserDetails bo);

}
