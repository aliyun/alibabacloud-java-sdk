// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsGroupCreateRequest extends TeaModel {
    /**
     * <p>The ID of the consumer group that you want to create. The value must meet the following requirements:</p>
     * <ul>
     * <li><p>The value must be 2 to 64 characters in length and can contain only letters, digits, hyphens (-), and underscores (_).</p>
     * </li>
     * <li><p>If the instance for which you want to create the group has a namespace, the group ID must be unique within the instance. It cannot be the same as an existing group ID or topic name in the instance. Group IDs can be the same across different instances. For example, a group ID in Instance A can be the same as a group ID or a topic name in Instance B.</p>
     * </li>
     * <li><p>If the instance for which you want to create the group does not have a namespace, the group ID must be globally unique across all instances and regions. It cannot be the same as any existing group ID or topic name.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>The group ID cannot be changed after the group is created.</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>To check whether an instance has a namespace, go to the <strong>Basic Information</strong> section on the <strong>Instance Details</strong> page in the ApsaraMQ for RocketMQ console.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>GID_test_groupId</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The protocol to which the group ID applies. Group IDs for the TCP and HTTP protocols cannot be used interchangeably. Create a separate group ID for each protocol. Valid values:</p>
     * <ul>
     * <li><p><strong>tcp</strong>: This is the default value. The created group ID applies only to message sending and receiving over the TCP protocol.</p>
     * </li>
     * <li><p><strong>http</strong>: The created group ID applies only to message sending and receiving over the HTTP protocol.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>tcp</p>
     */
    @NameInMap("GroupType")
    public String groupType;

    /**
     * <p>The ID of the instance to which the group belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>MQ_INST_111111111111_DOxxxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The remarks on the group.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Remark")
    public String remark;

    public static OnsGroupCreateRequest build(java.util.Map<String, ?> map) throws Exception {
        OnsGroupCreateRequest self = new OnsGroupCreateRequest();
        return TeaModel.build(map, self);
    }

    public OnsGroupCreateRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public OnsGroupCreateRequest setGroupType(String groupType) {
        this.groupType = groupType;
        return this;
    }
    public String getGroupType() {
        return this.groupType;
    }

    public OnsGroupCreateRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public OnsGroupCreateRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

}
