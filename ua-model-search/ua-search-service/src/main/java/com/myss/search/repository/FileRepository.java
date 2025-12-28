package com.myss.search.repository;

import com.myss.search.domain.FileDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 文件存储库
 */
@Repository
public interface FileRepository extends ElasticsearchRepository<FileDocument, Long> {

    /**
     * 按文件名查找文件 DTO
     *
     * @param fileName 文件名
     * @return {@link List}<{@link FileDocument}>
     */
    List<FileDocument> findFileDtoByFileName(String fileName);

}
