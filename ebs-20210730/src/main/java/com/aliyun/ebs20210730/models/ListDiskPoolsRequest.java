// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class ListDiskPoolsRequest extends TeaModel {
    /**
     * <p>The client token, which is a string used as an identifier for the client request.</p>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-42665544****</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The IDs of the DiskPool instances.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("DiskPoolIds")
    public java.util.List<String> diskPoolIds;

    /**
     * <p>The name of the DiskPool.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("DiskPoolName")
    public String diskPoolName;

    /**
     * <p>The maximum number of results to return for a token-based query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The query token. The value is the NextToken value returned by the previous API call.</p>
     * 
     * <strong>example:</strong>
     * <p>e71d8a535bd9c****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The paging settings for the number of entries per page in a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The statuses of the DiskPool instances.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("Status")
    public java.util.List<String> status;

    /**
     * <p>The zone ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai-f</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static ListDiskPoolsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDiskPoolsRequest self = new ListDiskPoolsRequest();
        return TeaModel.build(map, self);
    }

    public ListDiskPoolsRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public ListDiskPoolsRequest setDiskPoolIds(java.util.List<String> diskPoolIds) {
        this.diskPoolIds = diskPoolIds;
        return this;
    }
    public java.util.List<String> getDiskPoolIds() {
        return this.diskPoolIds;
    }

    public ListDiskPoolsRequest setDiskPoolName(String diskPoolName) {
        this.diskPoolName = diskPoolName;
        return this;
    }
    public String getDiskPoolName() {
        return this.diskPoolName;
    }

    public ListDiskPoolsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDiskPoolsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDiskPoolsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListDiskPoolsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListDiskPoolsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListDiskPoolsRequest setStatus(java.util.List<String> status) {
        this.status = status;
        return this;
    }
    public java.util.List<String> getStatus() {
        return this.status;
    }

    public ListDiskPoolsRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
