// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateTenantRolePolicyResponseBody extends TeaModel {
    /**
     * <p>Returns success if the operation is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The unique identifier of the API request. You can provide this identifier to troubleshoot API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateTenantRolePolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateTenantRolePolicyResponseBody self = new UpdateTenantRolePolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateTenantRolePolicyResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public UpdateTenantRolePolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
