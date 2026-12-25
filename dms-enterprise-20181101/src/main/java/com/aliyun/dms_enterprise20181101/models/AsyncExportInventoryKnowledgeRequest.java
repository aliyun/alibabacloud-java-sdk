// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class AsyncExportInventoryKnowledgeRequest extends TeaModel {
    /**
     * <p>The ID of the inventory task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1001</p>
     */
    @NameInMap("JobId")
    public Long jobId;

    /**
     * <p>The search keyword used for fuzzy matching of knowledge content.</p>
     * 
     * <strong>example:</strong>
     * <p>Order</p>
     */
    @NameInMap("Query")
    public String query;

    /**
     * <p>The filter for knowledge display types, such as TABLE, COLUMN, SQL, SEG, LINEAGE, and TERM.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE</p>
     */
    @NameInMap("ShowType")
    public String showType;

    /**
     * <p>The field used for sorting. Valid values: confidence and entityId. Default value: confidence.</p>
     * 
     * <strong>example:</strong>
     * <p>confidence</p>
     */
    @NameInMap("SortBy")
    public String sortBy;

    /**
     * <p>The sort order. Valid values: asc for ascending order and desc for descending order. Default value: desc.</p>
     * 
     * <strong>example:</strong>
     * <p>desc</p>
     */
    @NameInMap("SortOrder")
    public String sortOrder;

    public static AsyncExportInventoryKnowledgeRequest build(java.util.Map<String, ?> map) throws Exception {
        AsyncExportInventoryKnowledgeRequest self = new AsyncExportInventoryKnowledgeRequest();
        return TeaModel.build(map, self);
    }

    public AsyncExportInventoryKnowledgeRequest setJobId(Long jobId) {
        this.jobId = jobId;
        return this;
    }
    public Long getJobId() {
        return this.jobId;
    }

    public AsyncExportInventoryKnowledgeRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public AsyncExportInventoryKnowledgeRequest setShowType(String showType) {
        this.showType = showType;
        return this;
    }
    public String getShowType() {
        return this.showType;
    }

    public AsyncExportInventoryKnowledgeRequest setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    public String getSortBy() {
        return this.sortBy;
    }

    public AsyncExportInventoryKnowledgeRequest setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }
    public String getSortOrder() {
        return this.sortOrder;
    }

}
