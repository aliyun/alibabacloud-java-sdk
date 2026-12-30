// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class DescribeClusterResourceDetailResponseBody extends TeaModel {
    /**
     * <p>The operation status or POP error code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>The detailed usage of cluster resources.</p>
     */
    @NameInMap("Data")
    public DescribeClusterResourceDetailResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeClusterResourceDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeClusterResourceDetailResponseBody self = new DescribeClusterResourceDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeClusterResourceDetailResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public DescribeClusterResourceDetailResponseBody setData(DescribeClusterResourceDetailResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeClusterResourceDetailResponseBodyData getData() {
        return this.data;
    }

    public DescribeClusterResourceDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeClusterResourceDetailResponseBodyDataResourceGroupList extends TeaModel {
        /**
         * <p>The reserved parameter. This parameter is not applicable.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ClusterMode")
        public String clusterMode;

        /**
         * <p>The reserved parameter. This parameter is not applicable.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ClusterSizeResource")
        public String clusterSizeResource;

        /**
         * <p>Specifies whether the spot instance feature is enabled for the resource group. After you enable spot instances, the unit price of resources decreases, but the instances may be released. Valid values:</p>
         * <ul>
         * <li><strong>True</strong>: The spot instance feature is enabled.</li>
         * <li><strong>False</strong>: The spot instance feature is disabled.</li>
         * </ul>
         * <p>This parameter can be set to True only for job resource groups.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableSpot")
        public Boolean enableSpot;

        /**
         * <p>The reserved parameter. This parameter is not applicable.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("MaxClusterCount")
        public Integer maxClusterCount;

        /**
         * <p>The maximum reserved compute resources, in ACUs.</p>
         * 
         * <strong>example:</strong>
         * <p>128ACU</p>
         */
        @NameInMap("MaxComputeResource")
        public String maxComputeResource;

        /**
         * <p>The reserved parameter. This parameter is not applicable.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("MinClusterCount")
        public Integer minClusterCount;

        /**
         * <p>The minimum reserved compute resources, in ACUs.</p>
         * 
         * <strong>example:</strong>
         * <p>16ACU</p>
         */
        @NameInMap("MinComputeResource")
        public String minComputeResource;

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>17</p>
         */
        @NameInMap("PoolId")
        public Long poolId;

        /**
         * <p>The resource group name.</p>
         * 
         * <strong>example:</strong>
         * <p>testadb</p>
         */
        @NameInMap("PoolName")
        public String poolName;

        /**
         * <p>The resource group type.</p>
         * 
         * <strong>example:</strong>
         * <p>interactive</p>
         */
        @NameInMap("PoolType")
        public String poolType;

        /**
         * <p>The users in the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>user1</p>
         */
        @NameInMap("PoolUsers")
        public String poolUsers;

        /**
         * <p>The reserved parameter. This parameter is not applicable.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("RunningClusterCount")
        public Integer runningClusterCount;

        /**
         * <p>The resource group status. Valid values:</p>
         * <ul>
         * <li><strong>running</strong>: The resource group is running.</li>
         * <li><strong>deleting</strong>: The resource group is being deleted.</li>
         * <li><strong>scaling</strong>: The resource group is undergoing a specification change.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeClusterResourceDetailResponseBodyDataResourceGroupList build(java.util.Map<String, ?> map) throws Exception {
            DescribeClusterResourceDetailResponseBodyDataResourceGroupList self = new DescribeClusterResourceDetailResponseBodyDataResourceGroupList();
            return TeaModel.build(map, self);
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setClusterMode(String clusterMode) {
            this.clusterMode = clusterMode;
            return this;
        }
        public String getClusterMode() {
            return this.clusterMode;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setClusterSizeResource(String clusterSizeResource) {
            this.clusterSizeResource = clusterSizeResource;
            return this;
        }
        public String getClusterSizeResource() {
            return this.clusterSizeResource;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setEnableSpot(Boolean enableSpot) {
            this.enableSpot = enableSpot;
            return this;
        }
        public Boolean getEnableSpot() {
            return this.enableSpot;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setMaxClusterCount(Integer maxClusterCount) {
            this.maxClusterCount = maxClusterCount;
            return this;
        }
        public Integer getMaxClusterCount() {
            return this.maxClusterCount;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setMaxComputeResource(String maxComputeResource) {
            this.maxComputeResource = maxComputeResource;
            return this;
        }
        public String getMaxComputeResource() {
            return this.maxComputeResource;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setMinClusterCount(Integer minClusterCount) {
            this.minClusterCount = minClusterCount;
            return this;
        }
        public Integer getMinClusterCount() {
            return this.minClusterCount;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setMinComputeResource(String minComputeResource) {
            this.minComputeResource = minComputeResource;
            return this;
        }
        public String getMinComputeResource() {
            return this.minComputeResource;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setPoolId(Long poolId) {
            this.poolId = poolId;
            return this;
        }
        public Long getPoolId() {
            return this.poolId;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setPoolName(String poolName) {
            this.poolName = poolName;
            return this;
        }
        public String getPoolName() {
            return this.poolName;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setPoolType(String poolType) {
            this.poolType = poolType;
            return this;
        }
        public String getPoolType() {
            return this.poolType;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setPoolUsers(String poolUsers) {
            this.poolUsers = poolUsers;
            return this;
        }
        public String getPoolUsers() {
            return this.poolUsers;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setRunningClusterCount(Integer runningClusterCount) {
            this.runningClusterCount = runningClusterCount;
            return this;
        }
        public Integer getRunningClusterCount() {
            return this.runningClusterCount;
        }

        public DescribeClusterResourceDetailResponseBodyDataResourceGroupList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeClusterResourceDetailResponseBodyData extends TeaModel {
        /**
         * <p>The reserved compute resources. Valid values: 0 to 4096 ACUs, in steps of 16. One ACU is approximately equal to 1 core and 4 GB of memory.</p>
         * 
         * <strong>example:</strong>
         * <p>16ACU</p>
         */
        @NameInMap("ComputeResource")
        public String computeResource;

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>amv-adbxxxxx</p>
         */
        @NameInMap("DBClusterId")
        public String DBClusterId;

        /**
         * <p>The idle reserved compute resources. Valid values: 0 to 4096 ACUs, in steps of 16. One ACU is approximately equal to 1 core and 4 GB of memory.</p>
         * 
         * <strong>example:</strong>
         * <p>0ACU</p>
         */
        @NameInMap("FreeComputeResource")
        public String freeComputeResource;

        /**
         * <p>The list of resource groups.</p>
         */
        @NameInMap("ResourceGroupList")
        public java.util.List<DescribeClusterResourceDetailResponseBodyDataResourceGroupList> resourceGroupList;

        /**
         * <p>The reserved storage resources. Valid values: 0 to 2064 ACUs, in steps of 24. One ACU is approximately equal to 1 core and 4 GB of memory.</p>
         * 
         * <strong>example:</strong>
         * <p>24ACU</p>
         */
        @NameInMap("StorageResource")
        public String storageResource;

        public static DescribeClusterResourceDetailResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeClusterResourceDetailResponseBodyData self = new DescribeClusterResourceDetailResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeClusterResourceDetailResponseBodyData setComputeResource(String computeResource) {
            this.computeResource = computeResource;
            return this;
        }
        public String getComputeResource() {
            return this.computeResource;
        }

        public DescribeClusterResourceDetailResponseBodyData setDBClusterId(String DBClusterId) {
            this.DBClusterId = DBClusterId;
            return this;
        }
        public String getDBClusterId() {
            return this.DBClusterId;
        }

        public DescribeClusterResourceDetailResponseBodyData setFreeComputeResource(String freeComputeResource) {
            this.freeComputeResource = freeComputeResource;
            return this;
        }
        public String getFreeComputeResource() {
            return this.freeComputeResource;
        }

        public DescribeClusterResourceDetailResponseBodyData setResourceGroupList(java.util.List<DescribeClusterResourceDetailResponseBodyDataResourceGroupList> resourceGroupList) {
            this.resourceGroupList = resourceGroupList;
            return this;
        }
        public java.util.List<DescribeClusterResourceDetailResponseBodyDataResourceGroupList> getResourceGroupList() {
            return this.resourceGroupList;
        }

        public DescribeClusterResourceDetailResponseBodyData setStorageResource(String storageResource) {
            this.storageResource = storageResource;
            return this;
        }
        public String getStorageResource() {
            return this.storageResource;
        }

    }

}
