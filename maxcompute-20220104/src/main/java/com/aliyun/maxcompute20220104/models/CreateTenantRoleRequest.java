// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateTenantRoleRequest extends TeaModel {
    /**
     * <p>The JSON request body. The name field specifies the name of the new tenant role, and the policy field specifies an optional JSON string for the policy.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;name&quot;:&quot;example_reader&quot;}</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The region ID. If you do not specify this parameter, the region of the current request is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The ID of the MaxCompute tenant. If you do not specify this parameter, the tenant to which the current caller belongs is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static CreateTenantRoleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateTenantRoleRequest self = new CreateTenantRoleRequest();
        return TeaModel.build(map, self);
    }

    public CreateTenantRoleRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public CreateTenantRoleRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public CreateTenantRoleRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
