// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeChunk extends TeaModel {
    /**
     * <p>The knowledge base chunk ID.</p>
     * 
     * <strong>example:</strong>
     * <p>chunk_example001</p>
     */
    @NameInMap("ChunkId")
    public String chunkId;

    /**
     * <p>The extracted or parsed content.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample Technology provides enterprise software services</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The hierarchical title of the chunk in the original document.</p>
     * 
     * <strong>example:</strong>
     * <p>Products and services</p>
     */
    @NameInMap("HierarchicalTitle")
    public String hierarchicalTitle;

    /**
     * <p>The page number of the chunk in the source document.</p>
     * 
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
