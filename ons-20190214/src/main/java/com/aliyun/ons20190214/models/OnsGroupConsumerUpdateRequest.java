// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsGroupConsumerUpdateRequest extends TeaModel {
    /**
     * <p>The ID of the group to configure.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>GID_test_groupId</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The instance ID associated with the group ID to configure.</p>
     * 
     * <strong>example:</strong>
     * <p>MQ_INST_111111111111_DOxxxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>Specifies whether the consumer cluster associated with the group ID has the permission to read messages. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: The consumer cluster associated with the specified group ID has the permission to read messages.</p>
     * </li>
     * <li><p><strong>false</strong>: The consumer cluster associated with the specified group ID does not have the permission to read messages.</p>
     * </li>
     * </ul>
     * <p>Default value: <strong>true</strong>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ReadEnable")
    public Boolean readEnable;

    public static OnsGroupConsumerUpdateRequest build(java.util.Map<String, ?> map) throws Exception {
        OnsGroupConsumerUpdateRequest self = new OnsGroupConsumerUpdateRequest();
        return TeaModel.build(map, self);
    }

    public OnsGroupConsumerUpdateRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public OnsGroupConsumerUpdateRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public OnsGroupConsumerUpdateRequest setReadEnable(Boolean readEnable) {
        this.readEnable = readEnable;
        return this;
    }
    public Boolean getReadEnable() {
        return this.readEnable;
    }

}
