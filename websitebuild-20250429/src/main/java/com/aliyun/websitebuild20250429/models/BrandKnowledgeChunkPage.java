// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeChunkPage extends TeaModel {
    /**
     * <p>The current page number, starting from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPageNum")
    public Integer currentPageNum;

    /**
     * <p>The list of records on the current page.</p>
     */
    @NameInMap("Data")
    public java.util.List<BrandKnowledgeChunk> data;

    /**
     * <p>The maximum number of records returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The total number of matching records.</p>
     * 
     * <strong>example:</strong>
     * <p>28</p>
     */
    @NameInMap("TotalItemNum")
    public Integer totalItemNum;

    /**
     * <p>The total number of pages for matching records.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TotalPageNum")
    public Integer totalPageNum;

    public static BrandKnowledgeChunkPage build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeChunkPage self = new BrandKnowledgeChunkPage();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeChunkPage setCurrentPageNum(Integer currentPageNum) {
        this.currentPageNum = currentPageNum;
        return this;
    }
    public Integer getCurrentPageNum() {
        return this.currentPageNum;
    }

    public BrandKnowledgeChunkPage setData(java.util.List<BrandKnowledgeChunk> data) {
        this.data = data;
        return this;
    }
    public java.util.List<BrandKnowledgeChunk> getData() {
        return this.data;
    }

    public BrandKnowledgeChunkPage setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public BrandKnowledgeChunkPage setTotalItemNum(Integer totalItemNum) {
        this.totalItemNum = totalItemNum;
        return this;
    }
    public Integer getTotalItemNum() {
        return this.totalItemNum;
    }

    public BrandKnowledgeChunkPage setTotalPageNum(Integer totalPageNum) {
        this.totalPageNum = totalPageNum;
        return this;
    }
    public Integer getTotalPageNum() {
        return this.totalPageNum;
    }

}
