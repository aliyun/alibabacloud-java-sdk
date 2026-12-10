// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetDisasterRecoveryRequest extends TeaModel {
    /**
     * <p>You do not need to specify this parameter. The server determines the tenant based on the current caller identity. Passing this parameter does not change the query scope.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static GetDisasterRecoveryRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDisasterRecoveryRequest self = new GetDisasterRecoveryRequest();
        return TeaModel.build(map, self);
    }

    public GetDisasterRecoveryRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
