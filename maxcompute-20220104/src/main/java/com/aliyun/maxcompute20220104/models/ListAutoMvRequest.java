// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoMvRequest extends TeaModel {
    /**
     * <p>The start date for statistics in the yyyyMMdd format, inclusive.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20260101</p>
     */
    @NameInMap("from")
    public String from;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li>asc: ascending order</li>
     * <li>desc: descending order
     * Default value: desc.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>desc</p>
     */
    @NameInMap("order")
    public String order;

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
     * <p>The sort field. Valid values: count, savedCu, savedCalculation, savedTime, createTime, and costStorage. Default value: count.</p>
     * 
     * <strong>example:</strong>
     * <p>count</p>
     */
    @NameInMap("sortField")
    public String sortField;

    /**
     * <p>The end date for statistics in the yyyyMMdd format, inclusive. The value cannot be earlier than from.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20260107</p>
     */
    @NameInMap("to")
    public String to;

    public static ListAutoMvRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAutoMvRequest self = new ListAutoMvRequest();
        return TeaModel.build(map, self);
    }

    public ListAutoMvRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public ListAutoMvRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

    public ListAutoMvRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListAutoMvRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListAutoMvRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

    public ListAutoMvRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

}
