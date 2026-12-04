// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetEffectivePlanRequest extends TeaModel {
    /**
     * <p>The region where the MaxCompute quota resides. If omitted in the request, the region in the call context is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The MaxCompute tenant ID. If omitted in the request, the tenant in the call context is used.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static GetEffectivePlanRequest build(java.util.Map<String, ?> map) throws Exception {
        GetEffectivePlanRequest self = new GetEffectivePlanRequest();
        return TeaModel.build(map, self);
    }

    public GetEffectivePlanRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetEffectivePlanRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
