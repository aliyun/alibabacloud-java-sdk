// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterSuggestionRequest extends TeaModel {
    /**
     * <p>The date of the analysis batch, in the yyyyMMdd format. If this parameter is not specified, the latest batch of the corresponding dataset is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20251123</p>
     */
    @NameInMap("date")
    public String date;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li>true: Ascending order.</li>
     * <li>false: Descending order.
     * Default value: false.</li>
     * </ul>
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
     * <p>The sort field. Valid values: <code>score</code>, <code>savedShuffle</code>, and <code>bucketNum</code>. Default value: <code>score</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>score</p>
     */
    @NameInMap("sortField")
    public String sortField;

    public static ListAutoClusterSuggestionRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterSuggestionRequest self = new ListAutoClusterSuggestionRequest();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterSuggestionRequest setDate(String date) {
        this.date = date;
        return this;
    }
    public String getDate() {
        return this.date;
    }

    public ListAutoClusterSuggestionRequest setOrder(Boolean order) {
        this.order = order;
        return this;
    }
    public Boolean getOrder() {
        return this.order;
    }

    public ListAutoClusterSuggestionRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListAutoClusterSuggestionRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListAutoClusterSuggestionRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

}
