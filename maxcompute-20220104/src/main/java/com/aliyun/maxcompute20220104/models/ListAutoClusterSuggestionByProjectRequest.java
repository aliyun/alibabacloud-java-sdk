// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterSuggestionByProjectRequest extends TeaModel {
    /**
     * <p>The date of the analysis batch in the yyyyMMdd format. If this parameter is not specified, the latest batch of the corresponding dataset is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20251123</p>
     */
    @NameInMap("date")
    public String date;

    /**
     * <p>The sort order. A value of true indicates ascending order, and a value of false indicates descending order. Default value: false.</p>
     */
    @NameInMap("order")
    public Boolean order;

    /**
     * <p>The page number. Pages start from page 1. Default value: 1.</p>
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
     * <p>The field used for sorting. Valid values: score, savedShuffle, and bucketNum. Default value: score.</p>
     * 
     * <strong>example:</strong>
     * <p>score</p>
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

    public static ListAutoClusterSuggestionByProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterSuggestionByProjectRequest self = new ListAutoClusterSuggestionByProjectRequest();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterSuggestionByProjectRequest setDate(String date) {
        this.date = date;
        return this;
    }
    public String getDate() {
        return this.date;
    }

    public ListAutoClusterSuggestionByProjectRequest setOrder(Boolean order) {
        this.order = order;
        return this;
    }
    public Boolean getOrder() {
        return this.order;
    }

    public ListAutoClusterSuggestionByProjectRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListAutoClusterSuggestionByProjectRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListAutoClusterSuggestionByProjectRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

    public ListAutoClusterSuggestionByProjectRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

    public ListAutoClusterSuggestionByProjectRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
