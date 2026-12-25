// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class UpdatePoolResponseBody extends TeaModel {
    /**
     * <p>The ID of the modified pool.</p>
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

    public static UpdatePoolResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdatePoolResponseBody self = new UpdatePoolResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdatePoolResponseBody setPoolId(String poolId) {
        this.poolId = poolId;
        return this;
    }
    public String getPoolId() {
        return this.poolId;
    }

    public UpdatePoolResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
