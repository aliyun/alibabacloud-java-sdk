// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListProjectMvRecommendationsRequest extends TeaModel {
    /**
     * <p>The start date for the recommendation analysis. The format is yyyyMMdd.</p>
     * 
     * <strong>example:</strong>
     * <p>20261120</p>
     */
    @NameInMap("from")
    public String from;

    /**
     * <p>The sort order. Valid values: asc for ascending order, and desc for descending order. Default value: desc.</p>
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
     * <p>The number of entries per page. The value must be a positive integer. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The field used for sorting. Valid values: score, level, inputSize, complexity, calculation, affectInstanceCount, and ds. Default value: score.</p>
     * 
     * <strong>example:</strong>
     * <p>score</p>
     */
    @NameInMap("sortField")
    public String sortField;

    /**
     * <p>The filter condition for source tables. Separate multiple table names with commas.</p>
     * 
     * <strong>example:</strong>
     * <p>example_project.default.sales</p>
     */
    @NameInMap("tableName")
    public String tableName;

    /**
     * <p>The end date for the recommendation analysis. The format is yyyyMMdd.</p>
     * 
     * <strong>example:</strong>
     * <p>20261124</p>
     */
    @NameInMap("to")
    public String to;

    /**
     * <p>The operation types of the recommended SQL statements. A value of join indicates a join operation, and a value of aggregate indicates an aggregation operation. Separate multiple types with commas.</p>
     * 
     * <strong>example:</strong>
     * <p>aggregate</p>
     */
    @NameInMap("type")
    public String type;

    public static ListProjectMvRecommendationsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListProjectMvRecommendationsRequest self = new ListProjectMvRecommendationsRequest();
        return TeaModel.build(map, self);
    }

    public ListProjectMvRecommendationsRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public ListProjectMvRecommendationsRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

    public ListProjectMvRecommendationsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListProjectMvRecommendationsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListProjectMvRecommendationsRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

    public ListProjectMvRecommendationsRequest setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

    public ListProjectMvRecommendationsRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

    public ListProjectMvRecommendationsRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
