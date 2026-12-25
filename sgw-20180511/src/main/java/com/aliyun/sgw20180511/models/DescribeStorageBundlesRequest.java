// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeStorageBundlesRequest extends TeaModel {
    /**
     * <p>The region where the gateway cluster resides. You can call the DescribeRegions operation to obtain a valid region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BackendBucketRegionId")
    public String backendBucketRegionId;

    /**
     * <p>The page number of the gateway cluster list.</p>
     * <p>Start value: 1.</p>
     * <p>Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries to return on each page for a paged query.</p>
     * <p>Maximum value: 50.</p>
     * <p>Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static DescribeStorageBundlesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeStorageBundlesRequest self = new DescribeStorageBundlesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeStorageBundlesRequest setBackendBucketRegionId(String backendBucketRegionId) {
        this.backendBucketRegionId = backendBucketRegionId;
        return this;
    }
    public String getBackendBucketRegionId() {
        return this.backendBucketRegionId;
    }

    public DescribeStorageBundlesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeStorageBundlesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeStorageBundlesRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
