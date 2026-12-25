// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CloneStandardGroupRequest extends TeaModel {
    /**
     * <p>The description of the destination security rule set.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Group for instances in finance production environment</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the destination security rule set.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>finance-production</p>
     */
    @NameInMap("GroupName")
    public String groupName;

    /**
     * <p>The ID of the source security rule set.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SourceGroupId")
    public String sourceGroupId;

    public static CloneStandardGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        CloneStandardGroupRequest self = new CloneStandardGroupRequest();
        return TeaModel.build(map, self);
    }

    public CloneStandardGroupRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CloneStandardGroupRequest setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }
    public String getGroupName() {
        return this.groupName;
    }

    public CloneStandardGroupRequest setSourceGroupId(String sourceGroupId) {
        this.sourceGroupId = sourceGroupId;
        return this;
    }
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

}
