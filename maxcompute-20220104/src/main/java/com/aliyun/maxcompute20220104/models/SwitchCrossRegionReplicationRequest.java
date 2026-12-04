// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class SwitchCrossRegionReplicationRequest extends TeaModel {
    /**
     * <p>This parameter is optional. The server uses the tenant ID associated with the current request identity to verify project ownership. Specifying this parameter does not change the tenant that performs the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>1000000000000000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static SwitchCrossRegionReplicationRequest build(java.util.Map<String, ?> map) throws Exception {
        SwitchCrossRegionReplicationRequest self = new SwitchCrossRegionReplicationRequest();
        return TeaModel.build(map, self);
    }

    public SwitchCrossRegionReplicationRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
