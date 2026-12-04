// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveTenantRoleResponseBody extends TeaModel {
    /**
     * <p>Returns success if the operation succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The unique ID of the API request. You can provide this ID to troubleshoot API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static RemoveTenantRoleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveTenantRoleResponseBody self = new RemoveTenantRoleResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveTenantRoleResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public RemoveTenantRoleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
