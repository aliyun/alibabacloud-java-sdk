// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSnapshotsRequest extends TeaModel {
    /**
     * <p>The version of the protection policy. Valid values:</p>
     * <ul>
     * <li><strong>1.0.0</strong>: Version 1.0.0.</li>
     * <li><strong>2.0.0</strong>: Version 2.0.0.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2.0.0</p>
     */
    @NameInMap("ApiVersion")
    public String apiVersion;

    /**
     * <p>The page number of the page to return. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Specifies whether the server is an Alibaba Cloud ECS instance. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Yes.</li>
     * <li><strong>false</strong>: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsAliYunEcs")
    public String isAliYunEcs;

    /**
     * <p>The region where the server resides.</p>
     * <blockquote>
     * <p>This parameter is required if the Uuid parameter is not specified.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>us-east-1</p>
     */
    @NameInMap("MachineRegion")
    public String machineRegion;

    /**
     * <p>The name or IP address of the server to query.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.XX.XX</p>
     */
    @NameInMap("MachineRemark")
    public String machineRemark;

    /**
     * <p>The token that specifies the starting position of the query. If this parameter is left empty, the query starts from the beginning.</p>
     * <blockquote>
     * <p>You do not need to specify this parameter for the first call. The response to the first call contains the NextToken for the second call. The response to each subsequent call contains the NextToken for the next call.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>CAESGgoSChAKDGNvbXBsZXRlVGltZRABCgQiAggAGAAiQAoJAB4SwmEAAAAACjMDLgAAADFTNzMyZDMwMzAzMDM0NzY3YTZjNjI3NjZmNmU3MjcxNjk3NDY5MzY3MjY4****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The maximum number of entries to return on each page in a paging query.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of recoverable snapshot statuses. Valid values:</p>
     * <ul>
     * <li><strong>COMPLETE</strong>: Completed.</li>
     * <li><strong>PARTIAL_COMPLETE</strong>: Partially successful.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[&quot;COMPLETE&quot;]</p>
     */
    @NameInMap("StatusList")
    public String statusList;

    /**
     * <p>The UUID of the server to query.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeBackupPolicy~~">DescribeBackupPolicy</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>061d8042-59ff-416e-bc33-294a1cf5****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static DescribeSnapshotsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSnapshotsRequest self = new DescribeSnapshotsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSnapshotsRequest setApiVersion(String apiVersion) {
        this.apiVersion = apiVersion;
        return this;
    }
    public String getApiVersion() {
        return this.apiVersion;
    }

    public DescribeSnapshotsRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeSnapshotsRequest setIsAliYunEcs(String isAliYunEcs) {
        this.isAliYunEcs = isAliYunEcs;
        return this;
    }
    public String getIsAliYunEcs() {
        return this.isAliYunEcs;
    }

    public DescribeSnapshotsRequest setMachineRegion(String machineRegion) {
        this.machineRegion = machineRegion;
        return this;
    }
    public String getMachineRegion() {
        return this.machineRegion;
    }

    public DescribeSnapshotsRequest setMachineRemark(String machineRemark) {
        this.machineRemark = machineRemark;
        return this;
    }
    public String getMachineRemark() {
        return this.machineRemark;
    }

    public DescribeSnapshotsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeSnapshotsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeSnapshotsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeSnapshotsRequest setStatusList(String statusList) {
        this.statusList = statusList;
        return this;
    }
    public String getStatusList() {
        return this.statusList;
    }

    public DescribeSnapshotsRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
