// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveTenantUsersResponseBody extends TeaModel {
    /**
     * <p>Returns success if the operation succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The unique identifier of the API request. You can provide this identifier when troubleshooting call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static RemoveTenantUsersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveTenantUsersResponseBody self = new RemoveTenantUsersResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveTenantUsersResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public RemoveTenantUsersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
