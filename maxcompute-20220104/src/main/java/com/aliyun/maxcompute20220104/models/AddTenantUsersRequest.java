// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class AddTenantUsersRequest extends TeaModel {
    /**
     * <p>The JSON request body. The users field is a non-empty list of users. Each item must include an accountName. If the account name is prefixed with ALIYUN$ or RAM$, the user is added by account name. For other accounts, an accountId must also be provided. The roles field is an optional list of tenant role names.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;users&quot;:[{&quot;accountName&quot;:&quot;RAM$<a href="mailto:example-owner@example.com">example-owner@example.com</a>:analyst&quot;,&quot;roles&quot;:[&quot;example_reader&quot;]}]}</p>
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
     * <p>The MaxCompute tenant ID. If omitted, the tenant of the current caller is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static AddTenantUsersRequest build(java.util.Map<String, ?> map) throws Exception {
        AddTenantUsersRequest self = new AddTenantUsersRequest();
        return TeaModel.build(map, self);
    }

    public AddTenantUsersRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public AddTenantUsersRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public AddTenantUsersRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
