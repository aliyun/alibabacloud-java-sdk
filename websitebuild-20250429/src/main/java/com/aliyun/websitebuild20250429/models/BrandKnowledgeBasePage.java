// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeBasePage extends TeaModel {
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
    public java.util.List<BrandKnowledgeBase> data;

    /**
     * <p>The maximum number of records returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The total count of matching records.</p>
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

    public static BrandKnowledgeBasePage build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeBasePage self = new BrandKnowledgeBasePage();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeBasePage setCurrentPageNum(Integer currentPageNum) {
        this.currentPageNum = currentPageNum;
        return this;
    }
    public Integer getCurrentPageNum() {
        return this.currentPageNum;
    }

    public BrandKnowledgeBasePage setData(java.util.List<BrandKnowledgeBase> data) {
        this.data = data;
        return this;
    }
    public java.util.List<BrandKnowledgeBase> getData() {
        return this.data;
    }

    public BrandKnowledgeBasePage setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public BrandKnowledgeBasePage setTotalItemNum(Integer totalItemNum) {
        this.totalItemNum = totalItemNum;
        return this;
    }
    public Integer getTotalItemNum() {
        return this.totalItemNum;
    }

    public BrandKnowledgeBasePage setTotalPageNum(Integer totalPageNum) {
        this.totalPageNum = totalPageNum;
        return this;
    }
    public Integer getTotalPageNum() {
        return this.totalPageNum;
    }

}
