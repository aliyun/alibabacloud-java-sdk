// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dts20200101.models;

import com.aliyun.tea.*;

public class DescribeDtsJobsRequest extends TeaModel {
    /**
     * <p>The ID of the DTS dedicated cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>dtscluster_atyl3b5214uk***</p>
     */
    @NameInMap("DedicatedClusterId")
    public String dedicatedClusterId;

    /**
     * <p>The type of the destination database instance.</p>
     * 
     * <strong>example:</strong>
     * <p>RDS</p>
     */
    @NameInMap("DestProductType")
    public String destProductType;

    /**
     * <p>The environment tag of the DTS instance. Valid values:</p>
     * <ul>
     * <li><strong>normal</strong>: Normal.</li>
     * <li><strong>online</strong>: Online.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>normal</p>
     */
    @NameInMap("DtsBisLabel")
    public String dtsBisLabel;

    /**
     * <p>The ID of the data migration, data synchronization, or change tracking instance.</p>
     * <blockquote>
     * <p>Separate multiple instance IDs with commas (,). Make sure that the <strong>JobType</strong> parameter is set as expected.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>dtsi03e3zty16i****</p>
     */
    @NameInMap("DtsInstanceId")
    public String dtsInstanceId;

    /**
     * <p>The ID of the data migration, data synchronization, or change tracking task.</p>
     * <blockquote>
     * <ul>
     * <li>Separate multiple task IDs with commas (,). Make sure that the <strong>JobType</strong> parameter is set as expected.</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>This parameter does not fully support exact filtering by DtsJobId. To query the details of a single task by DtsJobId, call the <a href="https://help.aliyun.com/document_detail/208925.html">DescribeDtsJobDetail</a> operation.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>qa110wq5r93hb49</p>
     */
    @NameInMap("DtsJobId")
    public String dtsJobId;

    /**
     * <p>The ID of the DTS task.</p>
     * <blockquote>
     * <p>Generally, you do not need to specify this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>pk13r731m****</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The ID of the source or destination database instance corresponding to the <strong>InstanceType</strong> request parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-bp1966yuut4w3****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The type of the source or destination database instance.</p>
     * 
     * <strong>example:</strong>
     * <p>RDS</p>
     */
    @NameInMap("InstanceType")
    public String instanceType;

    /**
     * <p>The task type of the DTS instance. Valid values:</p>
     * <ul>
     * <li><strong>MIGRATION</strong>: Data migration (default).</li>
     * <li><strong>SYNC</strong>: Data synchronization.</li>
     * <li><strong>SUBSCRIBE</strong>: Change tracking.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>MIGRATION</p>
     */
    @NameInMap("JobType")
    public String jobType;

    /**
     * <p>Specifies the sorting basis for the instances when the response contains multiple DTS instances. Valid values:</p>
     * <ul>
     * <li><strong>CreateTime</strong>: Sorts by the creation time of the tasks.</li>
     * <li><strong>FinishTime</strong>: Sorts by the completion time of the tasks.</li>
     * <li><strong>duLimit</strong> (dedicated cluster tasks): Sorts by the upper limit of DUs used by the DTS tasks. This value is supported only for dedicated clusters.</li>
     * </ul>
     * <blockquote>
     * <p>You can also specify the <strong>OrderDirection</strong> parameter to set the sort order to ascending or descending.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>CreateTime</p>
     */
    @NameInMap("OrderColumn")
    public String orderColumn;

    /**
     * <p>Specifies the sort order of the instances. Valid values:</p>
     * <ul>
     * <li><strong>ASC</strong>: Ascending order.</li>
     * <li><strong>DESC</strong>: Descending order (default).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ASC</p>
     */
    @NameInMap("OrderDirection")
    public String orderDirection;

    @NameInMap("OwnerId")
    public String ownerId;

    /**
     * <p>The page number. The value must be greater than <strong>0</strong> and cannot exceed the maximum value of the Integer data type. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Valid values: <strong>10</strong>, <strong>20</strong>, and <strong>30</strong>. Default value: <strong>20</strong>. Maximum value: <strong>30</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The specific content of the query condition.</p>
     * <blockquote>
     * <p>You must specify the <strong>Type</strong> parameter in advance to define the query condition.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>dtspk3f13r731m****</p>
     */
    @NameInMap("Params")
    public String params;

    /**
     * <p>The region where the DTS instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmzawhxxc****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The type of the source database instance.</p>
     * 
     * <strong>example:</strong>
     * <p>RDS</p>
     */
    @NameInMap("SrcProductType")
    public String srcProductType;

    /**
     * <p>The status of the DTS instance. Valid values:</p>
     * <p>Status of a data migration task:</p>
     * <ul>
     * <li><strong>NotStarted</strong>: Not started.</li>
     * <li><strong>Prechecking</strong>: Prechecking.</li>
     * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
     * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
     * <li><strong>NotConfigured</strong>: Not configured.</li>
     * <li><strong>Migrating</strong>: Migrating.</li>
     * <li><strong>Suspending</strong>: Suspending.</li>
     * <li><strong>MigrationFailed</strong>: Migration failed.</li>
     * <li><strong>Finished</strong>: Completed.</li>
     * <li><strong>Retrying</strong>: Retrying.</li>
     * <li><strong>Upgrade</strong>: Upgrading.</li>
     * <li><strong>Locked</strong>: Locked.</li>
     * <li><strong>Downgrade</strong>: Downgrading.</li>
     * </ul>
     * <p>Status of a data synchronization task:</p>
     * <ul>
     * <li><strong>NotStarted</strong>: Not started.</li>
     * <li><strong>Prechecking</strong>: Prechecking.</li>
     * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
     * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
     * <li><strong>NotConfigured</strong>: Not configured.</li>
     * <li><strong>Initializing</strong>: Initial synchronization in progress.</li>
     * <li><strong>InitializeFailed</strong>: Initial synchronization failed.</li>
     * <li><strong>Synchronizing</strong>: Synchronizing.</li>
     * <li><strong>Failed</strong>: Synchronization failed.</li>
     * <li><strong>Suspending</strong>: Suspending.</li>
     * <li><strong>Modifying</strong>: Modifying synchronization objects.</li>
     * <li><strong>Finished</strong>: Completed.</li>
     * <li><strong>Retrying</strong>: Retrying.</li>
     * <li><strong>Upgrade</strong>: Upgrading.</li>
     * <li><strong>Locked</strong>: Locked.</li>
     * <li><strong>Downgrade</strong>: Downgrading.</li>
     * </ul>
     * <p>Status of a change tracking task:</p>
     * <ul>
     * <li><strong>NotConfigured</strong>: Not configured.</li>
     * <li><strong>NotStarted</strong>: Not started.</li>
     * <li><strong>Prechecking</strong>: Prechecking.</li>
     * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
     * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
     * <li><strong>Starting</strong>: Starting.</li>
     * <li><strong>Normal</strong>: Normal.</li>
     * <li><strong>Retrying</strong>: Retrying.</li>
     * <li><strong>Abnormal</strong>: Abnormal.</li>
     * <li><strong>Upgrade</strong>: Upgrading.</li>
     * <li><strong>Locked</strong>: Locked.</li>
     * <li><strong>Downgrade</strong>: Downgrading.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Migrating</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The tag search condition in JSON format.</p>
     * <blockquote>
     * <p>You can call the <strong>ListTagResources</strong> operation to query the keys and values of tags.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[     {         &quot;key&quot;: &quot;testK&quot;,         &quot;value&quot;: &quot;testV&quot;     }  ]</p>
     */
    @NameInMap("Tags")
    public String tags;

    /**
     * <p>Specifies the query condition. Valid values:</p>
     * <ul>
     * <li><strong>instance</strong>: queries by DTS instance ID.</li>
     * <li><strong>name</strong>: queries by DTS instance name. Fuzzy match is supported.</li>
     * <li><strong>srcRds</strong>: queries by the ID of the source RDS instance.</li>
     * <li><strong>rds</strong>: queries by the ID of the destination RDS instance.</li>
     * </ul>
     * <blockquote>
     * <p>You must specify the <strong>Params</strong> parameter to define the specific content of the query condition.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>instance</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>Specifies whether to exclude task objects from the response parameters (the <strong>DbObject</strong> parameter is not returned). Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Yes. The <strong>DbObject</strong> parameter is not included in the response.</li>
     * <li><strong>false</strong>: No. The <strong>DbObject</strong> parameter is included in the response, which can improve the response speed of the operation.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("WithoutDbList")
    public Boolean withoutDbList;

    /**
     * <p>Specifies whether the task is a seamless integration (Zero-ETL) task. Valid values:</p>
     * <ul>
     * <li><strong>false</strong>: No.</li>
     * <li><strong>true</strong>: Yes.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ZeroEtlJob")
    public Boolean zeroEtlJob;

    public static DescribeDtsJobsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDtsJobsRequest self = new DescribeDtsJobsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDtsJobsRequest setDedicatedClusterId(String dedicatedClusterId) {
        this.dedicatedClusterId = dedicatedClusterId;
        return this;
    }
    public String getDedicatedClusterId() {
        return this.dedicatedClusterId;
    }

    public DescribeDtsJobsRequest setDestProductType(String destProductType) {
        this.destProductType = destProductType;
        return this;
    }
    public String getDestProductType() {
        return this.destProductType;
    }

    public DescribeDtsJobsRequest setDtsBisLabel(String dtsBisLabel) {
        this.dtsBisLabel = dtsBisLabel;
        return this;
    }
    public String getDtsBisLabel() {
        return this.dtsBisLabel;
    }

    public DescribeDtsJobsRequest setDtsInstanceId(String dtsInstanceId) {
        this.dtsInstanceId = dtsInstanceId;
        return this;
    }
    public String getDtsInstanceId() {
        return this.dtsInstanceId;
    }

    public DescribeDtsJobsRequest setDtsJobId(String dtsJobId) {
        this.dtsJobId = dtsJobId;
        return this;
    }
    public String getDtsJobId() {
        return this.dtsJobId;
    }

    public DescribeDtsJobsRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public DescribeDtsJobsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeDtsJobsRequest setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }
    public String getInstanceType() {
        return this.instanceType;
    }

    public DescribeDtsJobsRequest setJobType(String jobType) {
        this.jobType = jobType;
        return this;
    }
    public String getJobType() {
        return this.jobType;
    }

    public DescribeDtsJobsRequest setOrderColumn(String orderColumn) {
        this.orderColumn = orderColumn;
        return this;
    }
    public String getOrderColumn() {
        return this.orderColumn;
    }

    public DescribeDtsJobsRequest setOrderDirection(String orderDirection) {
        this.orderDirection = orderDirection;
        return this;
    }
    public String getOrderDirection() {
        return this.orderDirection;
    }

    public DescribeDtsJobsRequest setOwnerId(String ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public String getOwnerId() {
        return this.ownerId;
    }

    public DescribeDtsJobsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDtsJobsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeDtsJobsRequest setParams(String params) {
        this.params = params;
        return this;
    }
    public String getParams() {
        return this.params;
    }

    public DescribeDtsJobsRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public DescribeDtsJobsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeDtsJobsRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public DescribeDtsJobsRequest setSrcProductType(String srcProductType) {
        this.srcProductType = srcProductType;
        return this;
    }
    public String getSrcProductType() {
        return this.srcProductType;
    }

    public DescribeDtsJobsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeDtsJobsRequest setTags(String tags) {
        this.tags = tags;
        return this;
    }
    public String getTags() {
        return this.tags;
    }

    public DescribeDtsJobsRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public DescribeDtsJobsRequest setWithoutDbList(Boolean withoutDbList) {
        this.withoutDbList = withoutDbList;
        return this;
    }
    public Boolean getWithoutDbList() {
        return this.withoutDbList;
    }

    public DescribeDtsJobsRequest setZeroEtlJob(Boolean zeroEtlJob) {
        this.zeroEtlJob = zeroEtlJob;
        return this;
    }
    public Boolean getZeroEtlJob() {
        return this.zeroEtlJob;
    }

}
