// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterInfoByProjectRequest extends TeaModel {
    /**
     * <p>Specifies the sort order. A value of true indicates ascending order. A value of false indicates descending order. Default value: false.</p>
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
     * <p>The name of the schema to which the table belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("schema")
    public String schema;

    /**
     * <p>Specifies the scope of benefit statistics. A value of false indicates that the daily benefits in the latest batch of data are retrieved. A value of true indicates that the cumulative benefits after clustering is applied are calculated. Default value: false.</p>
     */
    @NameInMap("sinceCreated")
    public Boolean sinceCreated;

    /**
     * <p>The sort field. Valid values: savedTime, savedCu, savedShuffle, benefitJobCount, and date. Default value: savedCu.</p>
     * 
     * <strong>example:</strong>
     * <p>savedCu</p>
     */
    @NameInMap("sortField")
    public String sortField;

    /**
     * <p>The name of the MaxCompute table.</p>
     * 
     * <strong>example:</strong>
     * <p>order_detail</p>
     */
    @NameInMap("table")
    public String table;

    public static ListAutoClusterInfoByProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterInfoByProjectRequest self = new ListAutoClusterInfoByProjectRequest();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterInfoByProjectRequest setOrder(Boolean order) {
        this.order = order;
        return this;
    }
    public Boolean getOrder() {
        return this.order;
    }

    public ListAutoClusterInfoByProjectRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListAutoClusterInfoByProjectRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListAutoClusterInfoByProjectRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

    public ListAutoClusterInfoByProjectRequest setSinceCreated(Boolean sinceCreated) {
        this.sinceCreated = sinceCreated;
        return this;
    }
    public Boolean getSinceCreated() {
        return this.sinceCreated;
    }

    public ListAutoClusterInfoByProjectRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

    public ListAutoClusterInfoByProjectRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
