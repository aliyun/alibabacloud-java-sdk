// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.smc20190601.models;

import com.aliyun.tea.*;

public class DescribeReplicationJobsRequest extends TeaModel {
    /**
     * <p>The business status of the migration task. Valid values:</p>
     * <ul>
     * <li>Preparing: Preparing.</li>
     * <li>Syncing: Synchronizing.</li>
     * <li>Processing: Processing.</li>
     * <li>Cleaning: Cleaning.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Preparing</p>
     */
    @NameInMap("BusinessStatus")
    public String businessStatus;

    /**
     * <p>The instance IDs.</p>
     */
    @NameInMap("InstanceId")
    public java.util.List<String> instanceId;

    /**
     * <p>The IDs of the migration tasks. Maximum value of N: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;j-bp19vlwm0tyigbmj****&quot;]</p>
     */
    @NameInMap("JobId")
    public java.util.List<String> jobId;

    /**
     * <p>The type of the migration task. Valid values:</p>
     * <ul>
     * <li>0: Server migration.</li>
     * <li>1: Operating system migration.</li>
     * <li>2: Cross-zone migration.</li>
     * <li>3: VMware agentless migration.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("JobType")
    public Integer jobType;

    /**
     * <p>The name of the migration task.</p>
     * 
     * <strong>example:</strong>
     * <p>testMigrationTaskName</p>
     */
    @NameInMap("Name")
    public String name;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The page number of the migration task list in the returned result. Pages start from 1.</p>
     * <p>Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The paging settings for the number of entries per page in a paged query. Maximum value: 50.</p>
     * <p>Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the destination Alibaba Cloud region to which the migration source is migrated.</p>
     * <p>For example, if you want to migrate a source server to the China (Hangzhou) region, set RegionId to <code>cn-hangzhou</code>. You can call the <a href="https://help.aliyun.com/document_detail/25609.html">DescribeRegions</a> operation to query the most recent region list.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmw3ty5y7****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    /**
     * <p>The IDs of the migration sources. Maximum value of N: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;s-bp1e2fsl57knvuug****&quot;]</p>
     */
    @NameInMap("SourceId")
    public java.util.List<String> sourceId;

    /**
     * <p>The main status of the migration task. Valid values:</p>
     * <ul>
     * <li>Ready: Not started.</li>
     * <li>Running: Running.</li>
     * <li>Stopped: Paused.</li>
     * <li>InError: Error.</li>
     * <li>Finished: Completed.</li>
     * <li>Waiting: Waiting.</li>
     * <li>Expired: Expired.</li>
     * <li>Deleting: Deleting.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Ready</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The tags that are added to Server Migration Center (SMC) resources.</p>
     */
    @NameInMap("Tag")
    public java.util.List<DescribeReplicationJobsRequestTag> tag;

    public static DescribeReplicationJobsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeReplicationJobsRequest self = new DescribeReplicationJobsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeReplicationJobsRequest setBusinessStatus(String businessStatus) {
        this.businessStatus = businessStatus;
        return this;
    }
    public String getBusinessStatus() {
        return this.businessStatus;
    }

    public DescribeReplicationJobsRequest setInstanceId(java.util.List<String> instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public java.util.List<String> getInstanceId() {
        return this.instanceId;
    }

    public DescribeReplicationJobsRequest setJobId(java.util.List<String> jobId) {
        this.jobId = jobId;
        return this;
    }
    public java.util.List<String> getJobId() {
        return this.jobId;
    }

    public DescribeReplicationJobsRequest setJobType(Integer jobType) {
        this.jobType = jobType;
        return this;
    }
    public Integer getJobType() {
        return this.jobType;
    }

    public DescribeReplicationJobsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeReplicationJobsRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public DescribeReplicationJobsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeReplicationJobsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeReplicationJobsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeReplicationJobsRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public DescribeReplicationJobsRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public DescribeReplicationJobsRequest setSourceId(java.util.List<String> sourceId) {
        this.sourceId = sourceId;
        return this;
    }
    public java.util.List<String> getSourceId() {
        return this.sourceId;
    }

    public DescribeReplicationJobsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeReplicationJobsRequest setTag(java.util.List<DescribeReplicationJobsRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<DescribeReplicationJobsRequestTag> getTag() {
        return this.tag;
    }

    public static class DescribeReplicationJobsRequestTag extends TeaModel {
        /**
         * <p>The key of the tag that is added to an SMC resource. Valid values of N: 1 to 20.</p>
         * <p>The tag key can be an empty string. The tag key can be up to 64 characters in length and cannot contain http:// or https://.</p>
         * 
         * <strong>example:</strong>
         * <p>TestKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the tag that is added to an SMC resource. Valid values of N: 1 to 20.</p>
         * <p>The tag value can be an empty string. The tag value can be up to 64 characters in length and cannot contain http:// or https://.</p>
         * 
         * <strong>example:</strong>
         * <p>TestValue</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeReplicationJobsRequestTag build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsRequestTag self = new DescribeReplicationJobsRequestTag();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeReplicationJobsRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
