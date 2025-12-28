package com.myss.file.convertor;

import com.myss.commons.model.vo.flie.FileVo;
import com.myss.file.domain.File;
import org.mapstruct.Mapper;

/**
 * 文件转换器
 */
@Mapper(componentModel = "spring")
public interface FileConvertor{

    FileVo po2vo(File file);
}