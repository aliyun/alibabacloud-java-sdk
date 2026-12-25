// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class AsyncExportInventoryAssetRequest extends TeaModel {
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
     * <p>The search keyword used for fuzzy matching of asset information such as table names.</p>
     * 
     * <strong>example:</strong>
     * <p>order</p>
     */
    @NameInMap("Query")
    public String query;

    /**
     * <p>The field by which to sort the results. Valid values: confidence and entityId. Default value: confidence.</p>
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

    public static AsyncExportInventoryAssetRequest build(java.util.Map<String, ?> map) throws Exception {
        AsyncExportInventoryAssetRequest self = new AsyncExportInventoryAssetRequest();
        return TeaModel.build(map, self);
    }

    public AsyncExportInventoryAssetRequest setJobId(Long jobId) {
        this.jobId = jobId;
        return this;
    }
    public Long getJobId() {
        return this.jobId;
    }

    public AsyncExportInventoryAssetRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public AsyncExportInventoryAssetRequest setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    public String getSortBy() {
        return this.sortBy;
    }

    public AsyncExportInventoryAssetRequest setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }
    public String getSortOrder() {
        return this.sortOrder;
    }

}
