// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyHybridPaidModuleSwitchRequest extends TeaModel {
    /**
     * <p>The switch for the hybrid billing feature. Valid values:</p>
     * <p><strong>0</strong>: Disabled.</p>
     * <p><strong>1</strong>: Enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("HybridSwitch")
    public Integer hybridSwitch;

    /**
     * <p>The hybrid billing instance ID.</p>
     * <blockquote>
     * <p>You can invoke the DescribeVersionConfig operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>sas-b5***</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    public static ModifyHybridPaidModuleSwitchRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyHybridPaidModuleSwitchRequest self = new ModifyHybridPaidModuleSwitchRequest();
        return TeaModel.build(map, self);
    }

    public ModifyHybridPaidModuleSwitchRequest setHybridSwitch(Integer hybridSwitch) {
        this.hybridSwitch = hybridSwitch;
        return this;
    }
    public Integer getHybridSwitch() {
        return this.hybridSwitch;
    }

    public ModifyHybridPaidModuleSwitchRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

}
