// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMaterializedViewsRequest extends TeaModel {
    /**
     * <p>The start date of the query. The format is yyyyMMdd.</p>
     * 
     * <strong>example:</strong>
     * <p>20261120</p>
     */
    @NameInMap("from")
    public String from;

    /**
     * <p>The filter condition for recommendation IDs. Separate multiple IDs with commas.</p>
     * 
     * <strong>example:</strong>
     * <p>a7b1d9e0f43c25a8</p>
     */
    @NameInMap("id")
    public String id;

    /**
     * <p>The name prefix of the materialized view.</p>
     * 
     * <strong>example:</strong>
     * <p>mv_sales</p>
     */
    @NameInMap("mvFilter")
    public String mvFilter;

    /**
     * <p>The sort order. Valid values: asc (ascending order) and desc (descending order). Default value: desc.</p>
     * 
     * <strong>example:</strong>
     * <p>desc</p>
     */
    @NameInMap("order")
    public String order;

    /**
     * <p>The owner of the materialized view.</p>
     * 
     * <strong>example:</strong>
     * <p>example_owner</p>
     */
    @NameInMap("owner")
    public String owner;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries per page. The value must be a positive integer. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The field used for sorting. Valid values: createTime, usedCount, savedCu, savedCalculation, savedTime, and the LastDay fields corresponding to the last four fields. Default value: createTime.</p>
     * 
     * <strong>example:</strong>
     * <p>createTime</p>
     */
    @NameInMap("sortField")
    public String sortField;

    /**
     * <p>The creation status used to filter materialized views. For example, CREATED indicates that the view is created, and CREATING indicates that the view is being created.</p>
     * 
     * <strong>example:</strong>
     * <p>CREATED</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The end date of the query. The format is yyyyMMdd.</p>
     * 
     * <strong>example:</strong>
     * <p>20261124</p>
     */
    @NameInMap("to")
    public String to;

    public static ListMaterializedViewsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMaterializedViewsRequest self = new ListMaterializedViewsRequest();
        return TeaModel.build(map, self);
    }

    public ListMaterializedViewsRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public ListMaterializedViewsRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public ListMaterializedViewsRequest setMvFilter(String mvFilter) {
        this.mvFilter = mvFilter;
        return this;
    }
    public String getMvFilter() {
        return this.mvFilter;
    }

    public ListMaterializedViewsRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

    public ListMaterializedViewsRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public ListMaterializedViewsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListMaterializedViewsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListMaterializedViewsRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

    public ListMaterializedViewsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListMaterializedViewsRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

}
