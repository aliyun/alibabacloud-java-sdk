// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeProtectionEntitiesRequest extends TeaModel {
    /**
     * <p>The ID of the protection group.</p>
     * 
     * <strong>example:</strong>
     * <p>pg-0000000000001</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The instance ID of the production instance.</p>
     * 
     * <strong>example:</strong>
     * <p>i-000000001</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The name of the production instance.</p>
     * 
     * <strong>example:</strong>
     * <p>iz001</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The instance ID of the protected instance.</p>
     * 
     * <strong>example:</strong>
     * <p>pi-0000000000001</p>
     */
    @NameInMap("ProtectionInstanceId")
    public String protectionInstanceId;

    /**
     * <p>The instance status of the protected instances. Refer to the output.</p>
     * 
     * <strong>example:</strong>
     * <p>replicating</p>
     */
    @NameInMap("Statuses")
    public String statuses;

    public static DescribeProtectionEntitiesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionEntitiesRequest self = new DescribeProtectionEntitiesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionEntitiesRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public DescribeProtectionEntitiesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeProtectionEntitiesRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public DescribeProtectionEntitiesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeProtectionEntitiesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeProtectionEntitiesRequest setProtectionInstanceId(String protectionInstanceId) {
        this.protectionInstanceId = protectionInstanceId;
        return this;
    }
    public String getProtectionInstanceId() {
        return this.protectionInstanceId;
    }

    public DescribeProtectionEntitiesRequest setStatuses(String statuses) {
        this.statuses = statuses;
        return this;
    }
    public String getStatuses() {
        return this.statuses;
    }

}
