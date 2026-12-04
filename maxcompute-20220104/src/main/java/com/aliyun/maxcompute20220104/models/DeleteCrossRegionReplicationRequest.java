// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class DeleteCrossRegionReplicationRequest extends TeaModel {
    /**
     * <p>Optional. The server determines the tenant based on the caller identity. Specifying this parameter does not change the tenant to which the operation belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>1000000000000000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static DeleteCrossRegionReplicationRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteCrossRegionReplicationRequest self = new DeleteCrossRegionReplicationRequest();
        return TeaModel.build(map, self);
    }

    public DeleteCrossRegionReplicationRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
