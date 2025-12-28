package com.myss.search.controller;

import com.google.common.collect.Lists;
import com.myss.commons.model.dto.PageDto;
import com.myss.commons.model.vo.PageVo;
import com.myss.commons.model.vo.R;
import com.myss.commons.model.vo.flie.FileVo;
import com.myss.search.convertor.FileConvertor;
import com.myss.search.domain.FileDocument;
import com.myss.search.repository.FileRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchPage;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * 搜索控制器
 */
@Tag(name = "搜索控制器")
@Slf4j
@RestController
@RequestMapping("/v1/public/search/")
@RequiredArgsConstructor
public class SearchController {

    private final FileRepository fileRepository;

//    private final ElasticsearchRestTemplate elasticsearchRestTemplate;

    private final FileConvertor fileConvertor;

    /**
     * 搜索所有
     *
     * @return {@link R}
     */
    @Operation(summary = "搜索所有")
    @GetMapping("/all")
    public R<List<FileDocument>> searchAll() {
        return R.ok(
                Lists.newArrayList(fileRepository.findAll())
        );
    }

    /**
     * 根据输入文本搜索
     *
     * @return {@link R}
     */
    @Operation(summary = "根据输入文本搜索")
    @GetMapping("/text/{text}")
    public R<List<FileDocument>> searchByText(@PathVariable("text") String text) {
        ArrayList<FileDocument> list = Lists.newArrayList(fileRepository.findFileDtoByFileName(text));
        return R.ok(list);
    }

    /**
     * 根据输入文本分页搜索
     *
     * @return {@link R}
     */
    @Operation(summary = "根据输入文本分页搜索")
    @GetMapping("/text/page/{text}")
    public PageVo<List<FileDocument>> searchByTextAndPage(
            @PathVariable String text, @NonNull @RequestBody PageDto pageRequest) {

//        //构建搜索条件
//        NativeSearchQuery build = new NativeSearchQueryBuilder()
//                .withQuery(QueryBuilders.matchQuery("fileName", text))
//                .withPageable(PageRequest.of(pageRequest.getPageNumber(), pageRequest.getPageSize()))
//                .build();
//        SearchHits<FileDocument> search = elasticsearchRestTemplate.search(build, FileDocument.class);
//        SearchPage<FileDocument> searchHits = SearchHitSupport.searchPageFor(search, build.getPageable());
//
//        for (SearchHit<FileDocument> discussPostSearchHit : searchHits) {
//            //高亮
//            log.info(discussPostSearchHit.getHighlightFields()
//                    .toString());
//            log.info(discussPostSearchHit.getContent()
//                    .toString());
//        }
//        return new PageVo<>(pageRequest, handleResponse(searchHits));
        return PageVo.ok();
    }

    /**
     * 新增文档
     *
     * @return {@link R}
     */
    @Operation(summary = "新增文档")
    @PostMapping("/add")
    public R<FileDocument> add(@RequestBody FileVo fileVo) {

        FileDocument fileDocument = fileConvertor.vo2doc(fileVo);
        FileDocument save = fileRepository.save(fileDocument);
        return R.ok(
                save
        );
    }


    private <T> List<T> handleResponse(SearchPage<T> searchHits) {
        ArrayList<T> list = new ArrayList<>();
        for (SearchHit<T> searchHit : searchHits) {
            T content = searchHit.getContent();
            list.add(content);
        }
        return list;
    }
}
