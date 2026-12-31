// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ClearKgDataShrinkRequest extends TeaModel {
    /**
     * <p>The command to clear the knowledge graph data.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("ClearCommand")
    public String clearCommandShrink;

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

    public static ClearKgDataShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ClearKgDataShrinkRequest self = new ClearKgDataShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ClearKgDataShrinkRequest setClearCommandShrink(String clearCommandShrink) {
        this.clearCommandShrink = clearCommandShrink;
        return this;
    }
    public String getClearCommandShrink() {
        return this.clearCommandShrink;
    }

    public ClearKgDataShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ClearKgDataShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

}
