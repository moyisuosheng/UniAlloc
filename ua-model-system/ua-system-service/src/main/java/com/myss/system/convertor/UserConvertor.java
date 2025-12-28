package com.myss.system.convertor;

import com.myss.commons.model.dto.RegisterDto;
import com.myss.commons.model.vo.system.UserVo;
import com.myss.system.domain.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * 用户转换器
 */
@Mapper(componentModel = "spring")
public interface UserConvertor {

    @Mapping(target = "usertype", ignore = true)
    @Mapping(target = "userPic", ignore = true)
    @Mapping(target = "intro", ignore = true)
    @Mapping(target = "gender", ignore = true)
    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "companyName", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "birthday", ignore = true)
    UserVo po2vo(User po);

    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "updateUser", ignore = true)
    @Mapping(target = "updateTime", ignore = true)
    @Mapping(target = "sex", ignore = true)
    @Mapping(target = "nickname", ignore = true)
    @Mapping(target = "idNumber", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "avatar", ignore = true)
    User vo2doc(UserVo vo);

    @Mapping(target = "updateUser", ignore = true)
    @Mapping(target = "updateTime", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "password",expression = "java(com.myss.commons.utils.MD5Util.md5(vo.getPassword()))")
    User dto2po(RegisterDto vo);
}