// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveTenantUsersRequest extends TeaModel {
    /**
     * <p>The JSON request body. The users field is a list of account ID strings for the users to remove. You can obtain the account IDs by calling ListTenantUsers.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;users&quot;:[&quot;1234567890123457&quot;]}</p>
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

    public static RemoveTenantUsersRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveTenantUsersRequest self = new RemoveTenantUsersRequest();
        return TeaModel.build(map, self);
    }

    public RemoveTenantUsersRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public RemoveTenantUsersRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public RemoveTenantUsersRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
