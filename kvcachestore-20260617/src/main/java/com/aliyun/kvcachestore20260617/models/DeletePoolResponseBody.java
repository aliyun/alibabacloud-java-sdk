// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class DeletePoolResponseBody extends TeaModel {
    /**
     * <p>Deleted Pool ID</p>
     * 
     * <strong>example:</strong>
     * <p>kvcs-pool-xxx</p>
     */
    @NameInMap("PoolId")
    public String poolId;

    /**
     * <p>Request ID</p>
     * 
     * <strong>example:</strong>
     * <p>request-id-xxx</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeletePoolResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeletePoolResponseBody self = new DeletePoolResponseBody();
        return TeaModel.build(map, self);
    }

    public DeletePoolResponseBody setPoolId(String poolId) {
        this.poolId = poolId;
        return this;
    }
    public String getPoolId() {
        return this.poolId;
    }

    public DeletePoolResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
