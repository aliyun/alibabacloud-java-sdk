// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class DeleteEndpointResponseBody extends TeaModel {
    /**
     * <p>Pool ID</p>
     * 
     * <strong>example:</strong>
     * <p>kvcs-pool-xxx</p>
     */
    @NameInMap("PoolId")
    public String poolId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id-xxx</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The endpoint status after the request is accepted. The value is Deleting. For idempotent requests on deleted records, Deleted is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>Deleting</p>
     */
    @NameInMap("Status")
    public String status;

    public static DeleteEndpointResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteEndpointResponseBody self = new DeleteEndpointResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteEndpointResponseBody setPoolId(String poolId) {
        this.poolId = poolId;
        return this;
    }
    public String getPoolId() {
        return this.poolId;
    }

    public DeleteEndpointResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteEndpointResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
