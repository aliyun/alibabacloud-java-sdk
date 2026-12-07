// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsInstanceUpdateRequest extends TeaModel {
    /**
     * <p>The ID of the instance whose name or description you want to update.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MQ_INST_188077086902****_BXSuW61e</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The updated name of the instance. The name must meet the following requirements:</p>
     * <ul>
     * <li><p>The instance name must be unique in the region where the instance is deployed.</p>
     * </li>
     * <li><p>The name must be 3 to 64 characters in length and can contain Chinese characters, letters, digits, hyphens (-), and underscores (_).</p>
     * </li>
     * <li><p>If you leave this parameter empty, the name is not updated.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>名字更新</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The updated description of the instance. If you leave this parameter empty, the description is not updated.</p>
     * 
     * <strong>example:</strong>
     * <p>备注更新</p>
     */
    @NameInMap("Remark")
    public String remark;

    public static OnsInstanceUpdateRequest build(java.util.Map<String, ?> map) throws Exception {
        OnsInstanceUpdateRequest self = new OnsInstanceUpdateRequest();
        return TeaModel.build(map, self);
    }

    public OnsInstanceUpdateRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public OnsInstanceUpdateRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public OnsInstanceUpdateRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

}
