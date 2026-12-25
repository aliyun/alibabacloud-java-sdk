// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class OpenSgwServiceResponseBody extends TeaModel {
    /**
     * <p>The order ID.</p>
     * 
     * <strong>example:</strong>
     * <p>2410000000****</p>
     */
    @NameInMap("OrderId")
    public String orderId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ECCBBC17-0C21-5272-9754-9C1AAF83****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static OpenSgwServiceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OpenSgwServiceResponseBody self = new OpenSgwServiceResponseBody();
        return TeaModel.build(map, self);
    }

    public OpenSgwServiceResponseBody setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }
    public String getOrderId() {
        return this.orderId;
    }

    public OpenSgwServiceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
