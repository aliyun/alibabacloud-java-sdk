// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class CreatePoolResponseBody extends TeaModel {
    /**
     * <p>The order ID in the Lingxiao sales domain. Production and deployment progress is subject to asynchronous processes. You can call GetPool to query the pool status.</p>
     * 
     * <strong>example:</strong>
     * <p>2026110400012345678</p>
     */
    @NameInMap("OrderId")
    public String orderId;

    /**
     * <p>The ID of the created pool, in the g3p-xxxxxx format.</p>
     * 
     * <strong>example:</strong>
     * <p>kvcs-pool-xxx</p>
     */
    @NameInMap("PoolId")
    public String poolId;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id-xxx</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreatePoolResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreatePoolResponseBody self = new CreatePoolResponseBody();
        return TeaModel.build(map, self);
    }

    public CreatePoolResponseBody setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }
    public String getOrderId() {
        return this.orderId;
    }

    public CreatePoolResponseBody setPoolId(String poolId) {
        this.poolId = poolId;
        return this;
    }
    public String getPoolId() {
        return this.poolId;
    }

    public CreatePoolResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
