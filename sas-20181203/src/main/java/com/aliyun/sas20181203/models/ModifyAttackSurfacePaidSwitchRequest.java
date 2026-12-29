// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyAttackSurfacePaidSwitchRequest extends TeaModel {
    /**
     * <p>The ID of the Attack Surface Management (ASM) instance. Subscription instances (with the as- or asm- prefix) and pay-as-you-go instances (with the asm-postpaid- prefix) are supported. The system automatically routes requests based on the prefix.</p>
     * <blockquote>
     * <p>You can call the GetAttackSurfaceConfig operation to query the instance ID.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>asm-inst-001</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The master switch for elastic metering. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Disabled.</li>
     * <li><strong>1</strong>: Enabled.
     * The switch is enabled only when the value is set to 1. Any other value is processed as 0 (Disabled).</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalSwitch")
    public Integer totalSwitch;

    public static ModifyAttackSurfacePaidSwitchRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyAttackSurfacePaidSwitchRequest self = new ModifyAttackSurfacePaidSwitchRequest();
        return TeaModel.build(map, self);
    }

    public ModifyAttackSurfacePaidSwitchRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyAttackSurfacePaidSwitchRequest setTotalSwitch(Integer totalSwitch) {
        this.totalSwitch = totalSwitch;
        return this;
    }
    public Integer getTotalSwitch() {
        return this.totalSwitch;
    }

}
