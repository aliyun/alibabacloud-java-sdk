// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dds20151201.models;

import com.aliyun.tea.*;

public class TransformDBInstanceToEcsResponseBody extends TeaModel {
    /**
     * <p>The ID of the order generated for the migration.</p>
     * 
     * <strong>example:</strong>
     * <p>21010996721****</p>
     */
    @NameInMap("OrderId")
    public String orderId;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>2F42BB4E-461F-5B55-A37C-53B1141C****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static TransformDBInstanceToEcsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TransformDBInstanceToEcsResponseBody self = new TransformDBInstanceToEcsResponseBody();
        return TeaModel.build(map, self);
    }

    public TransformDBInstanceToEcsResponseBody setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }
    public String getOrderId() {
        return this.orderId;
    }

    public TransformDBInstanceToEcsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
