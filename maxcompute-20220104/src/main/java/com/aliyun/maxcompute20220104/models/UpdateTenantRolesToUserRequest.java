// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateTenantRolesToUserRequest extends TeaModel {
    /**
     * <p>The JSON request body. The accountName and accountId parameters are used to identify the user. The grant parameter specifies the list of role names to grant, and the revoke parameter specifies the list of role names to revoke.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;accountName&quot;:&quot;RAM$<a href="mailto:example-owner@example.com">example-owner@example.com</a>:analyst&quot;,&quot;accountId&quot;:&quot;1234567890123457&quot;,&quot;grant&quot;:[&quot;example_reader&quot;]}</p>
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

    public static UpdateTenantRolesToUserRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTenantRolesToUserRequest self = new UpdateTenantRolesToUserRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTenantRolesToUserRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public UpdateTenantRolesToUserRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public UpdateTenantRolesToUserRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
