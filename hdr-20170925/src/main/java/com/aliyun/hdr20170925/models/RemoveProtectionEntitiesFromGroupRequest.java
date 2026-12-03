// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class RemoveProtectionEntitiesFromGroupRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable deletion protection. Valid values: true and false.</p>
     */
    @NameInMap("DeletionProtection")
    public Boolean deletionProtection;

    /**
     * <p>The protected instance IDs. Separate multiple IDs with commas. You can specify a maximum of 10 IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pi-0000000000001</p>
     */
    @NameInMap("EntityIds")
    public String entityIds;

    /**
     * <p>The ID of the protection group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pg-0000000000001</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    public static RemoveProtectionEntitiesFromGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveProtectionEntitiesFromGroupRequest self = new RemoveProtectionEntitiesFromGroupRequest();
        return TeaModel.build(map, self);
    }

    public RemoveProtectionEntitiesFromGroupRequest setDeletionProtection(Boolean deletionProtection) {
        this.deletionProtection = deletionProtection;
        return this;
    }
    public Boolean getDeletionProtection() {
        return this.deletionProtection;
    }

    public RemoveProtectionEntitiesFromGroupRequest setEntityIds(String entityIds) {
        this.entityIds = entityIds;
        return this;
    }
    public String getEntityIds() {
        return this.entityIds;
    }

    public RemoveProtectionEntitiesFromGroupRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

}
