// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeMaterialPage extends TeaModel {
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
    public java.util.List<BrandKnowledgeMaterial> data;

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
     * <p>The total page count for matching records.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TotalPageNum")
    public Integer totalPageNum;

    public static BrandKnowledgeMaterialPage build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeMaterialPage self = new BrandKnowledgeMaterialPage();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeMaterialPage setCurrentPageNum(Integer currentPageNum) {
        this.currentPageNum = currentPageNum;
        return this;
    }
    public Integer getCurrentPageNum() {
        return this.currentPageNum;
    }

    public BrandKnowledgeMaterialPage setData(java.util.List<BrandKnowledgeMaterial> data) {
        this.data = data;
        return this;
    }
    public java.util.List<BrandKnowledgeMaterial> getData() {
        return this.data;
    }

    public BrandKnowledgeMaterialPage setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public BrandKnowledgeMaterialPage setTotalItemNum(Integer totalItemNum) {
        this.totalItemNum = totalItemNum;
        return this;
    }
    public Integer getTotalItemNum() {
        return this.totalItemNum;
    }

    public BrandKnowledgeMaterialPage setTotalPageNum(Integer totalPageNum) {
        this.totalPageNum = totalPageNum;
        return this;
    }
    public Integer getTotalPageNum() {
        return this.totalPageNum;
    }

}
