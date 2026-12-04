// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionByProjectRequest extends TeaModel {
    /**
     * <p>Specifies whether to sort the results in ascending order by the specified field. Default value: false, which indicates descending order.</p>
     */
    @NameInMap("ascOrder")
    public Boolean ascOrder;

    /**
     * <p>The sort field. Valid values: size, price, suggestedPrice, savedPrice, lastAccessTime, and createTime. Default value: savedPrice.</p>
     * 
     * <strong>example:</strong>
     * <p>savedPrice</p>
     */
    @NameInMap("orderColumn")
    public String orderColumn;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The number of records to return per page. Default value: 10. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The partition name or partition expression prefix. If omitted, all partitions are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>ds=20260101</p>
     */
    @NameInMap("partition")
    public String partition;

    /**
     * <p>The MaxCompute region ID. If omitted, the region in the request context is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The schema to which the table belongs. Default value: default.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schema")
    public String schema;

    /**
     * <p>The suggested storage type. Valid values: standard (standard storage), lowfrequency (low-frequency storage), and longterm (long-term storage).</p>
     * 
     * <strong>example:</strong>
     * <p>lowfrequency</p>
     */
    @NameInMap("suggestType")
    public String suggestType;

    /**
     * <p>The table name prefix. If omitted, all tables are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("table")
    public String table;

    /**
     * <p>The MaxCompute tenant ID. If omitted, the tenant in the request context is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    /**
     * <p>The current storage type. Valid values: standard (standard storage), lowfrequency (low-frequency storage), and longterm (long-term storage).</p>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("type")
    public String type;

    public static GetStorageSuggestionByProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionByProjectRequest self = new GetStorageSuggestionByProjectRequest();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionByProjectRequest setAscOrder(Boolean ascOrder) {
        this.ascOrder = ascOrder;
        return this;
    }
    public Boolean getAscOrder() {
        return this.ascOrder;
    }

    public GetStorageSuggestionByProjectRequest setOrderColumn(String orderColumn) {
        this.orderColumn = orderColumn;
        return this;
    }
    public String getOrderColumn() {
        return this.orderColumn;
    }

    public GetStorageSuggestionByProjectRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public GetStorageSuggestionByProjectRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public GetStorageSuggestionByProjectRequest setPartition(String partition) {
        this.partition = partition;
        return this;
    }
    public String getPartition() {
        return this.partition;
    }

    public GetStorageSuggestionByProjectRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetStorageSuggestionByProjectRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

    public GetStorageSuggestionByProjectRequest setSuggestType(String suggestType) {
        this.suggestType = suggestType;
        return this;
    }
    public String getSuggestType() {
        return this.suggestType;
    }

    public GetStorageSuggestionByProjectRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

    public GetStorageSuggestionByProjectRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public GetStorageSuggestionByProjectRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
