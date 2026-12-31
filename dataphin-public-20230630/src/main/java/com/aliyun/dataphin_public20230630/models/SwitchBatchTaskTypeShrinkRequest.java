// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SwitchBatchTaskTypeShrinkRequest extends TeaModel {
    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>The command to switch the offline task type.</p>
     */
    @NameInMap("SwitchCommand")
    public String switchCommandShrink;

    public static SwitchBatchTaskTypeShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SwitchBatchTaskTypeShrinkRequest self = new SwitchBatchTaskTypeShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SwitchBatchTaskTypeShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public SwitchBatchTaskTypeShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public SwitchBatchTaskTypeShrinkRequest setSwitchCommandShrink(String switchCommandShrink) {
        this.switchCommandShrink = switchCommandShrink;
        return this;
    }
    public String getSwitchCommandShrink() {
        return this.switchCommandShrink;
    }

}
