// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterInfoRequest extends TeaModel {
    /**
     * <p>The sort order. A value of true indicates ascending order. A value of false indicates descending order. Default value: false.</p>
     */
    @NameInMap("order")
    public Boolean order;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries per page. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The benefit statistics scope. A value of false indicates that the daily benefits from the latest batch of data are retrieved. A value of true indicates that the cumulative benefits after clustering is applied are calculated. Default value: false.</p>
     */
    @NameInMap("sinceCreated")
    public Boolean sinceCreated;

    /**
     * <p>The sort field. Valid values: <code>savedTime</code>, <code>savedCu</code>, <code>savedShuffle</code>, <code>benefitJobCount</code>, and <code>date</code>. Default value: <code>savedCu</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>savedCu</p>
     */
    @NameInMap("sortField")
    public String sortField;

    public static ListAutoClusterInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterInfoRequest self = new ListAutoClusterInfoRequest();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterInfoRequest setOrder(Boolean order) {
        this.order = order;
        return this;
    }
    public Boolean getOrder() {
        return this.order;
    }

    public ListAutoClusterInfoRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListAutoClusterInfoRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListAutoClusterInfoRequest setSinceCreated(Boolean sinceCreated) {
        this.sinceCreated = sinceCreated;
        return this;
    }
    public Boolean getSinceCreated() {
        return this.sinceCreated;
    }

    public ListAutoClusterInfoRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

}
