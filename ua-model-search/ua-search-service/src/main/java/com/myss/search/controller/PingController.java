package com.myss.search.controller;

import com.myss.commons.model.vo.R;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * ping 控制器
 */
@Tag(name = "ping 控制器")
@Slf4j
@RestController
@RequestMapping("/v1/public/ping/")
@RequiredArgsConstructor
public class PingController {


    @Operation(summary = "ping")
    @GetMapping()
    public R<String> ping() {
        return R.ok("ping");
    }

}
