// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateTenantRolePolicyRequest extends TeaModel {
    /**
     * <p>The JSON request body, which contains the policy field. The value is a JSON string of the policy.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;policy&quot;:&quot;{&quot;Statement&quot;:[],&quot;Version&quot;:&quot;1&quot;}&quot;}</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The region ID. If omitted, the region of the current request is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The MaxCompute tenant ID. If omitted, the tenant to which the current caller belongs is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static UpdateTenantRolePolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTenantRolePolicyRequest self = new UpdateTenantRolePolicyRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTenantRolePolicyRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public UpdateTenantRolePolicyRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public UpdateTenantRolePolicyRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
