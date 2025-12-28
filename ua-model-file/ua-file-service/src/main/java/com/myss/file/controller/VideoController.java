package com.myss.file.controller;


import com.myss.file.convertor.FileConvertor;
import com.myss.file.domain.File;
import com.myss.file.service.FileService;
import com.myss.commons.enums.ResultCode;
import com.myss.commons.model.vo.R;
import com.myss.commons.model.vo.flie.FileVo;
import com.myss.web.exception.CustomException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

/**
 * 视频控制器
 */
@Tag(name = "视频控制器")
@Controller
@RestController
@RequestMapping("/v1/public/video")
@Slf4j
@RequiredArgsConstructor
public class VideoController {

    private final FileService fileService;

    private final FileConvertor fileConvertor;

    @Operation(summary = "ping")
    @GetMapping("/ping")
    public R<String> ping() throws
                            Exception {
//        throw new CustomException(ResultCode.ERROR);
        return R.ok("ok");
    }

    @Operation(summary = "根据 id 获取视频")
    @GetMapping("/{id}")
    public R<FileVo> getVideoById(@PathVariable Long id) {
        File file = fileService.getById(id);
        if (Objects.isNull(file)) {
            throw new CustomException(ResultCode.NOT_FOUND);
        } else {
            return R.ok(fileConvertor.po2vo(file));
        }

    }


}
