// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionRequest extends TeaModel {
    /**
     * <p>Specifies whether to sort the results in ascending order based on the specified field. Default value: false, which indicates descending order.</p>
     */
    @NameInMap("ascOrder")
    public Boolean ascOrder;

    /**
     * <p>The sort field. Valid values: price, suggestedPrice, and savedPrice. Default value: savedPrice.</p>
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
     * <p>The project name prefix. If omitted, all projects are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("projectPrefix")
    public String projectPrefix;

    /**
     * <p>The MaxCompute region ID. If omitted, the region in the request context is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The MaxCompute tenant ID. If omitted, the tenant in the request context is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static GetStorageSuggestionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionRequest self = new GetStorageSuggestionRequest();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionRequest setAscOrder(Boolean ascOrder) {
        this.ascOrder = ascOrder;
        return this;
    }
    public Boolean getAscOrder() {
        return this.ascOrder;
    }

    public GetStorageSuggestionRequest setOrderColumn(String orderColumn) {
        this.orderColumn = orderColumn;
        return this;
    }
    public String getOrderColumn() {
        return this.orderColumn;
    }

    public GetStorageSuggestionRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public GetStorageSuggestionRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public GetStorageSuggestionRequest setProjectPrefix(String projectPrefix) {
        this.projectPrefix = projectPrefix;
        return this;
    }
    public String getProjectPrefix() {
        return this.projectPrefix;
    }

    public GetStorageSuggestionRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetStorageSuggestionRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
