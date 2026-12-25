// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class AddPoolEndpointServiceWhitelistUidsResponseBody extends TeaModel {
    /**
     * <p>The ID of the pool to which the whitelist is added.</p>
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

    public static AddPoolEndpointServiceWhitelistUidsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddPoolEndpointServiceWhitelistUidsResponseBody self = new AddPoolEndpointServiceWhitelistUidsResponseBody();
        return TeaModel.build(map, self);
    }

    public AddPoolEndpointServiceWhitelistUidsResponseBody setPoolId(String poolId) {
        this.poolId = poolId;
        return this;
    }
    public String getPoolId() {
        return this.poolId;
    }

    public AddPoolEndpointServiceWhitelistUidsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
