// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class AddProtectionEntitiesIntoGroupRequest extends TeaModel {
    /**
     * <p>The agent port.</p>
     * 
     * <strong>example:</strong>
     * <p>9080</p>
     */
    @NameInMap("AgentPort")
    public Integer agentPort;

    /**
     * <p>Specifies whether to enable deletion protection. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.</li>
     * </ul>
     */
    @NameInMap("DeletionProtection")
    public Boolean deletionProtection;

    /**
     * <p>The ID of the protection group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pg-0000000000001</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The ECS instance IDs. Separate multiple IDs with commas. You can specify up to 10 IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>i-0000000000001</p>
     */
    @NameInMap("InstanceIds")
    public String instanceIds;

    /**
     * <p>The ID of the storage set. Specify the storage set to be used by drill cloud disks.</p>
     * 
     * <strong>example:</strong>
     * <p>ss-0000000000001</p>
     */
    @NameInMap("StorageSetId")
    public String storageSetId;

    /**
     * <p>The partition number of the storage set.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("StorageSetPartitionNumber")
    public Integer storageSetPartitionNumber;

    public static AddProtectionEntitiesIntoGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        AddProtectionEntitiesIntoGroupRequest self = new AddProtectionEntitiesIntoGroupRequest();
        return TeaModel.build(map, self);
    }

    public AddProtectionEntitiesIntoGroupRequest setAgentPort(Integer agentPort) {
        this.agentPort = agentPort;
        return this;
    }
    public Integer getAgentPort() {
        return this.agentPort;
    }

    public AddProtectionEntitiesIntoGroupRequest setDeletionProtection(Boolean deletionProtection) {
        this.deletionProtection = deletionProtection;
        return this;
    }
    public Boolean getDeletionProtection() {
        return this.deletionProtection;
    }

    public AddProtectionEntitiesIntoGroupRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public AddProtectionEntitiesIntoGroupRequest setInstanceIds(String instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public String getInstanceIds() {
        return this.instanceIds;
    }

    public AddProtectionEntitiesIntoGroupRequest setStorageSetId(String storageSetId) {
        this.storageSetId = storageSetId;
        return this;
    }
    public String getStorageSetId() {
        return this.storageSetId;
    }

    public AddProtectionEntitiesIntoGroupRequest setStorageSetPartitionNumber(Integer storageSetPartitionNumber) {
        this.storageSetPartitionNumber = storageSetPartitionNumber;
        return this;
    }
    public Integer getStorageSetPartitionNumber() {
        return this.storageSetPartitionNumber;
    }

}
