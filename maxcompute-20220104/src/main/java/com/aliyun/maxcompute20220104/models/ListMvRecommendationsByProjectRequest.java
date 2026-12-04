// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMvRecommendationsByProjectRequest extends TeaModel {
    /**
     * <p>The start date of the recommendation analysis. The format is yyyyMMdd.</p>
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
     * <p>The end date of the recommendation analysis. The format is yyyyMMdd.</p>
     * 
     * <strong>example:</strong>
     * <p>20261124</p>
     */
    @NameInMap("to")
    public String to;

    /**
     * <p>The operation types of the recommended SQL statement. A value of join indicates a join operation, and a value of aggregate indicates an aggregation operation. Separate multiple types with commas.</p>
     * 
     * <strong>example:</strong>
     * <p>aggregate</p>
     */
    @NameInMap("type")
    public String type;

    public static ListMvRecommendationsByProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMvRecommendationsByProjectRequest self = new ListMvRecommendationsByProjectRequest();
        return TeaModel.build(map, self);
    }

    public ListMvRecommendationsByProjectRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public ListMvRecommendationsByProjectRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

    public ListMvRecommendationsByProjectRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListMvRecommendationsByProjectRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListMvRecommendationsByProjectRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

    public ListMvRecommendationsByProjectRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

    public ListMvRecommendationsByProjectRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
