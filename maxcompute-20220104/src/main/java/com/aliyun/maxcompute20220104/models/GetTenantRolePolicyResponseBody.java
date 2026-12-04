// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetTenantRolePolicyResponseBody extends TeaModel {
    /**
     * <p>The JSON string of the policy.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Statement&quot;:[],&quot;Version&quot;:&quot;1&quot;}</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The unique identifier of the API request. Provide this identifier when troubleshooting API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetTenantRolePolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTenantRolePolicyResponseBody self = new GetTenantRolePolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTenantRolePolicyResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public GetTenantRolePolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
