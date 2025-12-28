package com.myss.search.convertor;

import com.myss.commons.model.vo.flie.FileVo;
import com.myss.search.domain.FileDocument;
import org.mapstruct.Mapper;

/**
 * 文件转换器
 */
@Mapper(componentModel = "spring")
public interface FileConvertor {

    FileVo doc2vo(FileDocument document);

    FileDocument vo2doc(FileVo vo);
}