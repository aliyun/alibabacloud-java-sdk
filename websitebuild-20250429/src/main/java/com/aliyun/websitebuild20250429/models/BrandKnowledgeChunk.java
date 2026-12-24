// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeChunk extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>chunk_example001</p>
     */
    @NameInMap("ChunkId")
    public String chunkId;

    /**
     * <strong>example:</strong>
     * <p>示例科技提供企业软件服务。</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <strong>example:</strong>
     * <p>产品与服务</p>
     */
    @NameInMap("HierarchicalTitle")
    public String hierarchicalTitle;

    /**
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    public static BrandKnowledgeChunk build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeChunk self = new BrandKnowledgeChunk();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeChunk setChunkId(String chunkId) {
        this.chunkId = chunkId;
        return this;
    }
    public String getChunkId() {
        return this.chunkId;
    }

    public BrandKnowledgeChunk setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public BrandKnowledgeChunk setHierarchicalTitle(String hierarchicalTitle) {
        this.hierarchicalTitle = hierarchicalTitle;
        return this;
    }
    public String getHierarchicalTitle() {
        return this.hierarchicalTitle;
    }

    public BrandKnowledgeChunk setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

}
