// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpcipam20230228.models;

import com.aliyun.tea.*;

public class ListIpamResourceDiscoveriesResponseBody extends TeaModel {
    /**
     * <p>The number of entries returned for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Count")
    public Integer count;

    /**
     * <p>The resource discovery instances.</p>
     */
    @NameInMap("IpamResourceDiscoveries")
    public java.util.List<ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries> ipamResourceDiscoveries;

    /**
     * <p>The maximum number of entries to return for a single request. Valid values: 1 to 100. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next query. Valid values:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, no subsequent query is available.</li>
     * <li>If <strong>NextToken</strong> returns a value, the value indicates the token for the next query.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FFmyTO70tTpLG6I3FmYAXGKPd****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>86137597-443F-5B66-B9B6-8514E0C50B8F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListIpamResourceDiscoveriesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIpamResourceDiscoveriesResponseBody self = new ListIpamResourceDiscoveriesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIpamResourceDiscoveriesResponseBody setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public ListIpamResourceDiscoveriesResponseBody setIpamResourceDiscoveries(java.util.List<ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries> ipamResourceDiscoveries) {
        this.ipamResourceDiscoveries = ipamResourceDiscoveries;
        return this;
    }
    public java.util.List<ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries> getIpamResourceDiscoveries() {
        return this.ipamResourceDiscoveries;
    }

    public ListIpamResourceDiscoveriesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIpamResourceDiscoveriesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIpamResourceDiscoveriesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIpamResourceDiscoveriesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveriesTags extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>FinanceDept</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>FinanceJoshua</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveriesTags build(java.util.Map<String, ?> map) throws Exception {
            ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveriesTags self = new ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveriesTags();
            return TeaModel.build(map, self);
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveriesTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveriesTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries extends TeaModel {
        /**
         * <p>The time when the resource discovery was created. The time is displayed in the ISO 8601 standard in the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-07-01T02:05:23Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description of the resource discovery.</p>
         * 
         * <strong>example:</strong>
         * <p>test description</p>
         */
        @NameInMap("IpamResourceDiscoveryDescription")
        public String ipamResourceDiscoveryDescription;

        /**
         * <p>The instance ID of the resource discovery.</p>
         * 
         * <strong>example:</strong>
         * <p>ipam-res-disco-jt5f2af2u6nk2z321****</p>
         */
        @NameInMap("IpamResourceDiscoveryId")
        public String ipamResourceDiscoveryId;

        /**
         * <p>The name of the resource discovery.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("IpamResourceDiscoveryName")
        public String ipamResourceDiscoveryName;

        /**
         * <p>The status of the resource discovery instance. Valid values:</p>
         * <ul>
         * <li><strong>Creating</strong>: The instance is being created.</li>
         * <li><strong>Created</strong>: The instance is created.</li>
         * <li><strong>Modifying</strong>: The instance is being modified.</li>
         * <li><strong>Deleting</strong>: The instance is being deleted.</li>
         * <li><strong>Deleted</strong>: The instance is deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Created</p>
         */
        @NameInMap("IpamResourceDiscoveryStatus")
        public String ipamResourceDiscoveryStatus;

        /**
         * <p>The operating regions of the resource discovery.</p>
         */
        @NameInMap("OperatingRegionList")
        public java.util.List<String> operatingRegionList;

        /**
         * <p>The Alibaba Cloud account ID of the owner of the resource discovery instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1210123456******</p>
         */
        @NameInMap("OwnerId")
        public Long ownerId;

        /**
         * <p>The region ID of the queried resource discovery instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The resource group ID of the resource discovery.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-aek2sermdd6****</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The sharing status of the resource discovery.</p>
         * <ul>
         * <li><p>If the value is empty, the resource discovery is a regular instance.</p>
         * </li>
         * <li><p>If the value is Shared, the resource discovery is obtained through sharing.</p>
         * </li>
         * <li><p>If the value is Sharing, the resource discovery is being shared.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Shared</p>
         */
        @NameInMap("ShareType")
        public String shareType;

        /**
         * <p>The tags.</p>
         */
        @NameInMap("Tags")
        public java.util.List<ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveriesTags> tags;

        /**
         * <p>The type of the resource discovery.</p>
         * 
         * <strong>example:</strong>
         * <p>system</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries build(java.util.Map<String, ?> map) throws Exception {
            ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries self = new ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries();
            return TeaModel.build(map, self);
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setIpamResourceDiscoveryDescription(String ipamResourceDiscoveryDescription) {
            this.ipamResourceDiscoveryDescription = ipamResourceDiscoveryDescription;
            return this;
        }
        public String getIpamResourceDiscoveryDescription() {
            return this.ipamResourceDiscoveryDescription;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setIpamResourceDiscoveryId(String ipamResourceDiscoveryId) {
            this.ipamResourceDiscoveryId = ipamResourceDiscoveryId;
            return this;
        }
        public String getIpamResourceDiscoveryId() {
            return this.ipamResourceDiscoveryId;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setIpamResourceDiscoveryName(String ipamResourceDiscoveryName) {
            this.ipamResourceDiscoveryName = ipamResourceDiscoveryName;
            return this;
        }
        public String getIpamResourceDiscoveryName() {
            return this.ipamResourceDiscoveryName;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setIpamResourceDiscoveryStatus(String ipamResourceDiscoveryStatus) {
            this.ipamResourceDiscoveryStatus = ipamResourceDiscoveryStatus;
            return this;
        }
        public String getIpamResourceDiscoveryStatus() {
            return this.ipamResourceDiscoveryStatus;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setOperatingRegionList(java.util.List<String> operatingRegionList) {
            this.operatingRegionList = operatingRegionList;
            return this;
        }
        public java.util.List<String> getOperatingRegionList() {
            return this.operatingRegionList;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setOwnerId(Long ownerId) {
            this.ownerId = ownerId;
            return this;
        }
        public Long getOwnerId() {
            return this.ownerId;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setShareType(String shareType) {
            this.shareType = shareType;
            return this;
        }
        public String getShareType() {
            return this.shareType;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setTags(java.util.List<ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveriesTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveriesTags> getTags() {
            return this.tags;
        }

        public ListIpamResourceDiscoveriesResponseBodyIpamResourceDiscoveries setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
