package com.myss.file.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.myss.file.domain.File;

import java.util.List;
import java.util.Map;

/**
 * 针对表【file(文件信息)】的数据库操作Mapper
 */
public interface FileMapper extends BaseMapper<File> {

    //    @MapKey("file_identifier")
    Map verifyFiles(List<String> hashList);

    String ping();

}




