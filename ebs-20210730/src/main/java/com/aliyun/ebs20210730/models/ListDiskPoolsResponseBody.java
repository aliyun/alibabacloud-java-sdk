// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class ListDiskPoolsResponseBody extends TeaModel {
    /**
     * <p>The list of DiskPool instances.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("DiskPools")
    public java.util.List<ListDiskPoolsResponseBodyDiskPools> diskPools;

    /**
     * <p>The maximum number of results returned for the current request.</p>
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
     * <p>NextToken</p>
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
     * <p>The number of entries returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID. This ID is returned regardless of whether the API call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>AAA478A0-BEE6-1D42-BEB6-A9CFEAD6****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListDiskPoolsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDiskPoolsResponseBody self = new ListDiskPoolsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDiskPoolsResponseBody setDiskPools(java.util.List<ListDiskPoolsResponseBodyDiskPools> diskPools) {
        this.diskPools = diskPools;
        return this;
    }
    public java.util.List<ListDiskPoolsResponseBodyDiskPools> getDiskPools() {
        return this.diskPools;
    }

    public ListDiskPoolsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDiskPoolsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDiskPoolsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListDiskPoolsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListDiskPoolsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListDiskPoolsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListDiskPoolsResponseBodyDiskPools extends TeaModel {
        /**
         * <p>The Alibaba Cloud account ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1295858888******</p>
         */
        @NameInMap("AliUid")
        public String aliUid;

        /**
         * <p>The automatic expansion policy.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("AutoResizePolicy")
        public String autoResizePolicy;

        /**
         * <p>The performance density, which is the throughput provisioned per GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>0.1</p>
         */
        @NameInMap("BpsPerGb")
        public Double bpsPerGb;

        /**
         * <p>The capacity of the DiskPool in GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>10240</p>
         */
        @NameInMap("CapacityGb")
        public Long capacityGb;

        /**
         * <p>The creation timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1797584227</p>
         */
        @NameInMap("CreateAt")
        public Long createAt;

        /**
         * <p>The release timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1797584227</p>
         */
        @NameInMap("DeleteAt")
        public Long deleteAt;

        /**
         * <p>The number of created cloud disks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("DeviceCreatedCount")
        public Long deviceCreatedCount;

        /**
         * <p>The total capacity of the created cloud disks.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("DeviceCreatedSizeGb")
        public Long deviceCreatedSizeGb;

        /**
         * <p>Currently unused.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("DeviceUsedSizeBytes")
        public Long deviceUsedSizeBytes;

        /**
         * <p>The cloud disk category. Valid values:</p>
         * <p>cloud_agentic_disk: Agentic Disk.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_agentic_disk</p>
         */
        @NameInMap("DiskCategory")
        public String diskCategory;

        /**
         * <p>The ID of the DiskPool instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dp-xxxx</p>
         */
        @NameInMap("DiskPoolId")
        public String diskPoolId;

        /**
         * <p>The name of the DiskPool.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("DiskPoolName")
        public String diskPoolName;

        /**
         * <p>Specifies whether to enable automatic capacity expansion. Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableAutoExpand")
        public Boolean enableAutoExpand;

        /**
         * <p>Specifies whether to enable automatic scale-in for the cluster. Default value: false. This parameter cannot be modified.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("EnableAutoShrink")
        public Boolean enableAutoShrink;

        /**
         * <p>The timestamp of the last expansion.</p>
         * 
         * <strong>example:</strong>
         * <p>1797584227</p>
         */
        @NameInMap("LastResizeAt")
        public Long lastResizeAt;

        /**
         * <p>The modification timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1797584227</p>
         */
        @NameInMap("ModifyAt")
        public Long modifyAt;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The status of the DiskPool.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The DiskPool type. Valid values:</p>
         * <p>Standard: Basic. Default value: Standard.</p>
         * 
         * <strong>example:</strong>
         * <p>Standard</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The timestamp of the type change.</p>
         * 
         * <strong>example:</strong>
         * <p>1797584227</p>
         */
        @NameInMap("TypeChangedAt")
        public Long typeChangedAt;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai-f</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static ListDiskPoolsResponseBodyDiskPools build(java.util.Map<String, ?> map) throws Exception {
            ListDiskPoolsResponseBodyDiskPools self = new ListDiskPoolsResponseBodyDiskPools();
            return TeaModel.build(map, self);
        }

        public ListDiskPoolsResponseBodyDiskPools setAliUid(String aliUid) {
            this.aliUid = aliUid;
            return this;
        }
        public String getAliUid() {
            return this.aliUid;
        }

        public ListDiskPoolsResponseBodyDiskPools setAutoResizePolicy(String autoResizePolicy) {
            this.autoResizePolicy = autoResizePolicy;
            return this;
        }
        public String getAutoResizePolicy() {
            return this.autoResizePolicy;
        }

        public ListDiskPoolsResponseBodyDiskPools setBpsPerGb(Double bpsPerGb) {
            this.bpsPerGb = bpsPerGb;
            return this;
        }
        public Double getBpsPerGb() {
            return this.bpsPerGb;
        }

        public ListDiskPoolsResponseBodyDiskPools setCapacityGb(Long capacityGb) {
            this.capacityGb = capacityGb;
            return this;
        }
        public Long getCapacityGb() {
            return this.capacityGb;
        }

        public ListDiskPoolsResponseBodyDiskPools setCreateAt(Long createAt) {
            this.createAt = createAt;
            return this;
        }
        public Long getCreateAt() {
            return this.createAt;
        }

        public ListDiskPoolsResponseBodyDiskPools setDeleteAt(Long deleteAt) {
            this.deleteAt = deleteAt;
            return this;
        }
        public Long getDeleteAt() {
            return this.deleteAt;
        }

        public ListDiskPoolsResponseBodyDiskPools setDeviceCreatedCount(Long deviceCreatedCount) {
            this.deviceCreatedCount = deviceCreatedCount;
            return this;
        }
        public Long getDeviceCreatedCount() {
            return this.deviceCreatedCount;
        }

        public ListDiskPoolsResponseBodyDiskPools setDeviceCreatedSizeGb(Long deviceCreatedSizeGb) {
            this.deviceCreatedSizeGb = deviceCreatedSizeGb;
            return this;
        }
        public Long getDeviceCreatedSizeGb() {
            return this.deviceCreatedSizeGb;
        }

        public ListDiskPoolsResponseBodyDiskPools setDeviceUsedSizeBytes(Long deviceUsedSizeBytes) {
            this.deviceUsedSizeBytes = deviceUsedSizeBytes;
            return this;
        }
        public Long getDeviceUsedSizeBytes() {
            return this.deviceUsedSizeBytes;
        }

        public ListDiskPoolsResponseBodyDiskPools setDiskCategory(String diskCategory) {
            this.diskCategory = diskCategory;
            return this;
        }
        public String getDiskCategory() {
            return this.diskCategory;
        }

        public ListDiskPoolsResponseBodyDiskPools setDiskPoolId(String diskPoolId) {
            this.diskPoolId = diskPoolId;
            return this;
        }
        public String getDiskPoolId() {
            return this.diskPoolId;
        }

        public ListDiskPoolsResponseBodyDiskPools setDiskPoolName(String diskPoolName) {
            this.diskPoolName = diskPoolName;
            return this;
        }
        public String getDiskPoolName() {
            return this.diskPoolName;
        }

        public ListDiskPoolsResponseBodyDiskPools setEnableAutoExpand(Boolean enableAutoExpand) {
            this.enableAutoExpand = enableAutoExpand;
            return this;
        }
        public Boolean getEnableAutoExpand() {
            return this.enableAutoExpand;
        }

        public ListDiskPoolsResponseBodyDiskPools setEnableAutoShrink(Boolean enableAutoShrink) {
            this.enableAutoShrink = enableAutoShrink;
            return this;
        }
        public Boolean getEnableAutoShrink() {
            return this.enableAutoShrink;
        }

        public ListDiskPoolsResponseBodyDiskPools setLastResizeAt(Long lastResizeAt) {
            this.lastResizeAt = lastResizeAt;
            return this;
        }
        public Long getLastResizeAt() {
            return this.lastResizeAt;
        }

        public ListDiskPoolsResponseBodyDiskPools setModifyAt(Long modifyAt) {
            this.modifyAt = modifyAt;
            return this;
        }
        public Long getModifyAt() {
            return this.modifyAt;
        }

        public ListDiskPoolsResponseBodyDiskPools setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListDiskPoolsResponseBodyDiskPools setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListDiskPoolsResponseBodyDiskPools setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListDiskPoolsResponseBodyDiskPools setTypeChangedAt(Long typeChangedAt) {
            this.typeChangedAt = typeChangedAt;
            return this;
        }
        public Long getTypeChangedAt() {
            return this.typeChangedAt;
        }

        public ListDiskPoolsResponseBodyDiskPools setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
